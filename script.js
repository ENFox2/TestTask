document.addEventListener('DOMContentLoaded', () => {
    const dots = document.querySelectorAll('.city-dot');
    
    dots.forEach(dot => {
        dot.addEventListener('mouseenter', () => {
            dots.forEach(d => {
                if (d !== dot) {
                    d.style.opacity = '0.5';
                }
            });
        });
        
        dot.addEventListener('mouseleave', () => {
            dots.forEach(d => {
                d.style.opacity = '1';
            });
        });
    });

    // Animate connection lines on load
    const lines = document.querySelectorAll('.connection-lines line');
    lines.forEach((line, index) => {
        line.style.animationDelay = `${index * 0.3}s`;
    });
});
