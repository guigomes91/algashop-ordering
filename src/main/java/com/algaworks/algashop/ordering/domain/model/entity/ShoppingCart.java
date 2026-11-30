package com.algaworks.algashop.ordering.domain.model.entity;

import com.algaworks.algashop.ordering.domain.model.valueobject.id.ShoppingCartId;

public class ShoppingCart implements AggregateRoot<ShoppingCartId> {

    private ShoppingCartId id;

    public ShoppingCartId id() {
        return id;
    }
}
