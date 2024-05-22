package com.betrybe.museumfinder.solution;

import com.betrybe.museumfinder.database.MuseumFakeDatabase;
import com.betrybe.museumfinder.dto.CollectionTypeCount;
import com.betrybe.museumfinder.service.CollectionTypeService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.anyString;

@SpringBootTest
public class CollectionTypeServiceTest {

  @Autowired
  private CollectionTypeService collectionTypeService;

  @MockBean
  private MuseumFakeDatabase museumFakeDatabase;

  @Test
  @DisplayName("Returns correct object when typesList exists.")
  public void testGetCollectionTypesCountSuccess() {
    String[] collectionTypes = {"hist", "imag"};
    long expectedCountPerType = 246L;
    long expectedTotalCount = 492L;

    CollectionTypeCount expectedCollectionTypeCount = new CollectionTypeCount(collectionTypes, expectedTotalCount);

    Mockito.when(museumFakeDatabase.countByCollectionType(anyString())).thenReturn(expectedCountPerType);

    CollectionTypeCount actualCollectionTypeCount = collectionTypeService.countByCollectionTypes("hist, imag");

    assertNotNull(actualCollectionTypeCount, "CollectionTypeCount should not be null");
    assertEquals(expectedTotalCount, actualCollectionTypeCount.count(), "Count should match expected value");
    assertArrayEquals(expectedCollectionTypeCount.collectionTypes(), actualCollectionTypeCount.collectionTypes(), "Collection types should match expected values");

    Mockito.verify(museumFakeDatabase).countByCollectionType("hist");
    Mockito.verify(museumFakeDatabase).countByCollectionType("imag");
  }
}
