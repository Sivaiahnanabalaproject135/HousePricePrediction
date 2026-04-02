document.addEventListener('DOMContentLoaded', function() {
    const form = document.getElementById('predictionForm');
    const resultContainer = document.getElementById('resultContainer');
    const errorContainer = document.getElementById('errorContainer');
    const predictButton = form.querySelector('.btn');

    form.addEventListener('submit', async function(e) {
        e.preventDefault();

        // Hide previous results
        resultContainer.classList.add('hidden');
        errorContainer.classList.add('hidden');

        // Get form values
        const size = parseFloat(document.getElementById('size').value);
        const bedrooms = parseFloat(document.getElementById('bedrooms').value);
        const location = parseFloat(document.getElementById('location').value);

        // Validate inputs
        if (!size || !bedrooms || !location) {
            showError('Please fill in all fields');
            return;
        }

        // Disable button during request
        predictButton.disabled = true;
        predictButton.textContent = 'Predicting...';

        try {
            // Send request to backend
            const response = await fetch('/api/predict', {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json',
                },
                body: JSON.stringify({
                    size: size,
                    bedrooms: bedrooms,
                    location: location
                })
            });

            if (!response.ok) {
                throw new Error(`HTTP error! status: ${response.status}`);
            }

            const data = await response.json();
            
            // Display result
            const price = data.price;
            const formattedPrice = new Intl.NumberFormat('en-US', {
                style: 'currency',
                currency: 'USD',
                minimumFractionDigits: 2,
                maximumFractionDigits: 2
            }).format(price);

            document.getElementById('predictedPrice').textContent = formattedPrice;
            resultContainer.classList.remove('hidden');

        } catch (error) {
            console.error('Error:', error);
            showError('Failed to get prediction. Make sure the server is running at localhost:8080');
        } finally {
            // Re-enable button
            predictButton.disabled = false;
            predictButton.textContent = 'Predict Price';
        }
    });

    function showError(message) {
        document.getElementById('errorMessage').textContent = message;
        errorContainer.classList.remove('hidden');
    }

    // Highlight inputs on focus
    const inputs = form.querySelectorAll('input');
    inputs.forEach(input => {
        input.addEventListener('focus', function() {
            this.style.borderColor = '#667eea';
        });
        input.addEventListener('blur', function() {
            this.style.borderColor = '#e0e0e0';
        });
    });
});
