# Repetitivas 
___
## PARA
- Cantidad de repeticiones conocidas de antemanao
- <u>**Iterador:</u>** Variable contabiliza la cantidad o estado del ciclo
- <u>**Variable de control:</u>** Determina una condicion para finalizacion del bucle

### Pseudocodigo ejemplo 1

PARA (i=0; i<5; i=i+1) HACER
 //logica a repetir
 MOSTRAR(i)
FINPARA

#### Traza

| i     | Pantalla |
|:-----:|:--------:|
| ~~0~~ |    0     |
| ~~1~~ |    1     |
| ~~2~~ |    2     |
| ~~3~~ |    3     |
| ~~4~~ |    4     |
| 5     |    -     |

### Pseudocodigo ejemplo 2

PARA (i=3; i<5; i=i+1) HACER
 //logica a repetir
 MOSTRAR(i)
FINPARA

#### Traza

| i     | Pantalla |
|:-----:|:--------:|
| ~~3~~ |    3     |
| ~~4~~ |    4     |
| 5     |    -     |

### Codigo
```java
for (int i = 0; i < 5 ; i++){
  //Bloque a repetir
}
```
