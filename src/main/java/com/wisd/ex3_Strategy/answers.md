** Q1-b) Citer quelques inconvénients de cette solution.
 - Le client depende de classes concrètes (VueCatalogue1 et VueCatalogue3) au lieu de dépendre d'une abstraction commune.
 - La modification d'une classe concrète affecte directement le client, ce qui rend le code moins flexible et plus difficile à maintenir.
 - Si de nouvelles vues sont ajoutées, le client doit être modifié pour les prendre en compte, ce qui viole le principe ouvert/fermé (Open/Closed Principle).
