package CarTests;

import CarMain.Car;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestCar {

    @Test
    public void testCar() {
        Car car = new Car();
        String expected = "OMX123";
        car.setRegNumber(expected);

        String actual = car.getRegNumber();
        assertEquals(expected, actual);


        }
//Arrange
        //Act

        //Assert

        //Arrange
       // LogicClass logik = new LogicClass();
        //String expected = ".-";
        //Act
        //String actual = logik.textToMorse("A");
        //Assert
       // assertEquals(expected, actual);
    }
}
//Skapa ett objekt av Car + autogenerera Car
//Car car = new Car();

//Metod för att lägga till registeringsnummer (t.ex. OMX123)

//Hämta registeringsnummer (spara som faktiskt resultat)
//Förväntat resultat (t.ex. OMX123)
//Jämför förväntat och faktiskt resultat