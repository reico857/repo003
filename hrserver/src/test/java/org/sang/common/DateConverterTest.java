package org.sang.common;

import org.junit.Assert;
import org.junit.Test;

import java.text.SimpleDateFormat;
import java.util.Date;

public class DateConverterTest {

    private final DateConverter converter = new DateConverter();
    private final SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");

    @Test
    public void shouldConvertValidDate() {
        Date date = converter.convert("2018-02-05");
        Assert.assertNotNull(date);
        Assert.assertEquals("2018-02-05", formatter.format(date));
    }

    @Test
    public void shouldReturnNullForEmptyInput() {
        Assert.assertNull(converter.convert(""));
        Assert.assertNull(converter.convert(null));
    }

    @Test
    public void shouldReturnNullForInvalidInput() {
        Assert.assertNull(converter.convert("invalid-date"));
    }
}
