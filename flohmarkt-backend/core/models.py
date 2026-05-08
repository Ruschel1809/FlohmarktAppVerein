from django.db import models

class Item(models.Model):
    CATEGORY_CHOICES = [
        ("clothes", "Kleidung"),
        ("toy", "Spielzeug"),
        ("book", "Bücher"),
        ("baby", "Babyausstattung"),
        ("other", "Sonstiges"),
    ]

    CONDITION_CHOICES = [
        ("new", "Neu"),
        ("vg", "Sehr gut"),
        ("g", "Gut"),
        ("ok", "Gebraucht"),
    ]

    title = models.CharField(max_length=200)
    description = models.TextField(blank=True)
    category = models.CharField(max_length=20, choices=CATEGORY_CHOICES)
    size_or_age = models.CharField(max_length=50, blank=True)
    condition = models.CharField(max_length=10, choices=CONDITION_CHOICES)
    price = models.DecimalField(max_digits=7, decimal_places=2, null=True, blank=True)
    is_giveaway = models.BooleanField(default=False)
    city = models.CharField(max_length=100)
    postal_code = models.CharField(max_length=10)
    created_at = models.DateTimeField(auto_now_add=True)

    def __str__(self):
        return self.title

