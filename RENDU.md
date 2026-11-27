# Atelier n°6 — API Gateway : Rendu (Parties 1 à 3)

## Partie 3 — Question 2.b : algorithme de load balancing par défaut

En lançant 2 instances du microservice Candidat (ports différents, même `spring.application.name=candidat`)
puis en envoyant plusieurs requêtes `GET http://localhost:8085/candidat/...`, les logs DEBUG
(`org.springframework.cloud.loadbalancer` / `org.springframework.cloud.gateway`) montrent que les instances
sont choisies **à tour de rôle** (8082, 8083, 8082, 8083, ...).

➡ L'algorithme par défaut est **Round Robin** (`RoundRobinLoadBalancer` de Spring Cloud LoadBalancer).

> Ajoutez ici la capture des logs.

## Partie 3 — Question 3 : autres algorithmes + Random sur Candidat

Autres stratégies de load balancing existantes :
- **Round Robin** : chaque instance à tour de rôle (défaut Spring Cloud LoadBalancer).
- **Random** : instance choisie aléatoirement (`RandomLoadBalancer`).
- **Weighted** : répartition selon un poids par instance (`WeightedServiceInstanceListSupplier`).
- **Least Connections / Weighted Response Time** : vers l'instance la moins chargée / la plus rapide.
- **Zone Avoidance / Zone preference** : privilégie les instances de la même zone.
- **Same instance preference / Request-based sticky session** : renvoie le client vers la même instance.
- **Health-check based** : écarte les instances non saines.

Mise en œuvre de Random **uniquement pour le service `candidat`** :
- `config/CandidatLoadBalancerConfig.java` : `@LoadBalancerClient(name = "candidat", configuration = RandomLoadBalancerConfig.class)`
- `config/RandomLoadBalancerConfig.java` : bean `RandomLoadBalancer` (sans `@Configuration` pour ne pas s'appliquer à tous les services).

Test : avec 2+ instances de Candidat, l'ordre des instances dans les logs devient aléatoire
(ex. 8083, 8083, 8082, 8083 ...), alors que `job` reste en Round Robin.

> Ajoutez ici la capture des logs.
