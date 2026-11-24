package com.vk.PetHub.util;

import com.vk.PetHub.exception.InvalidRequestParameterException;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

import java.util.Locale;
import java.util.Map;

@Component
public class SortMapper {
    private static final Map<String,String> ALLOWED_SORT_FIELDS = Map.of(
            "orderdate","orderDate",
            "totalamount","totalAmount",
            "id","id"
    );

    public static Sort resolveOrderSort(String sortField,String sortDir){
        String key = (sortField==null) ? "orderdate":sortField.trim().toLowerCase(Locale.ROOT);
        String property = ALLOWED_SORT_FIELDS.get(key);

        if(property==null){
            throw new InvalidRequestParameterException("Invalid sort field : "+sortField);
        }

        Sort.Direction direction = "asc".equalsIgnoreCase(sortDir)
                ? Sort.Direction.ASC
                : Sort.Direction.DESC;

        return Sort.by(direction,property).
                and(Sort.by(Sort.Direction.ASC,"id"));
    }
}
