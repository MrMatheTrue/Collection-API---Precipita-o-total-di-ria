# Precipitacao

## Como configurar

No arquivo `src/Main.java`, altere as variáveis no início do `main`:

```java
int ANO = 2025; // ano que deseja analisar
```

Para filtrar por mês em métodos específicos:

```java
service.mediaPorMes(ANO, 3);              // só março
service.topDiasMaiorPrecipitacao(ANO, 5); // top 5 dias
```

## Como rodar

```bash
javac -sourcepath src -d out src/Main.java
java -cp out Main
```
