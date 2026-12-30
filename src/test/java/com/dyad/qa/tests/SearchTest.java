package com.dyad.qa.tests;

import com.dyad.qa.pages.SearchPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SearchTest extends BaseTest{



    @Test

    public void verifySearch(){
         searchPage = new SearchPage();
        searchPage.SearchResult("Book");
        Assert.assertTrue(searchPage.getSearchResult());

    }
}
