package com.example;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.List;

import static org.junit.Assert.*;

@RunWith(MockitoJUnitRunner.class)
public class AlexTest {

    @Mock
    private Feline feline;
    private Alex alex;

    @Before
    public void setUp() throws Exception {
        alex = new Alex(feline);
    }
    @Test
    public void shouldCreateAlexSuccessfullyAndHaveMane() throws Exception {
        boolean hasMane = alex.doesHaveMane();

        assertTrue(hasMane);
    }

    @Test
    public void shouldReturnFriendsList() throws Exception {

        List<String> friends = alex.getFriends();

        assertEquals(List.of("Марти", "Глория", "Мелман"), friends);
    }

    @Test
    public void shouldReturnPlaceOfLiving() throws Exception {

        String place = alex.getPlaceOfLiving();

        assertEquals("Нью-Йоркский зоопарк", place);
    }

    @Test
    public void shouldReturnZeroKittens() throws Exception {
        int kittens = alex.getKittens();

        assertEquals(0, kittens);
    }

    @Test
    public void shouldNotInteractWithFelineWhenGetKittensCalled() throws Exception {

        alex.getKittens();

        Mockito.verifyNoInteractions(feline);
    }

    @Test
    public void shouldReturnFoodList() throws Exception {

        List<String> expectedFood = List.of("Животные", "Птицы", "Рыба");
        Mockito.when(feline.getFood("Хищник")).thenReturn(expectedFood);

        List<String> food = alex.getFood();

        assertEquals(expectedFood, food);
    }

    @Test
    public void shouldCallFelineGetFoodWithPredator() throws Exception {

        Mockito.when(feline.getFood("Хищник")).thenReturn(List.of("Животные"));

        alex.getFood();

        Mockito.verify(feline).getFood("Хищник");
    }
}