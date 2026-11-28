# Decorator-Pattern-SW

## Brewtiful Coffee Orders (Decorator Pattern)

Lab seatwork sa Java. Gumagamit ng Decorator Pattern para ma-compute ang presyo at mailista ang ingredients ng customized coffee orders.

## Structure

| Role | Class | Presyo |
|---|---|---|
| Component interface | `Coffee` | |
| Concrete component | `BlackCoffee` | ₱100.00 |
| Decorator abstraction | `CoffeeDecorator` | |
| Concrete decorator | `Milk` | +₱25.00 |
| Concrete decorator | `CaramelSyrup` | +₱40.00 |

## Paano i-run

```bash
javac -encoding UTF-8 CoffeeShop.java
java CoffeeShop
```

## Output

```
Black Coffee = ₱100.00
Black Coffee, Milk = ₱125.00
Black Coffee, Milk, Caramel Syrup = ₱165.00
Black Coffee, Milk, Milk = ₱150.00
```