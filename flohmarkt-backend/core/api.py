from rest_framework import viewsets, permissions
from .models import Item
from .serializers import ItemSerializer

class ItemViewSet(viewsets.ModelViewSet):
    queryset = Item.objects.all().order_by('-created_at')
    serializer_class = ItemSerializer

    def get_permissions(self):
        # Lesen ist öffentlich (GET, HEAD, OPTIONS)
        if self.request.method in ["GET", "HEAD", "OPTIONS"]:
            return [permissions.AllowAny()]
        # Schreiben nur mit Login
        return [permissions.IsAuthenticated()]