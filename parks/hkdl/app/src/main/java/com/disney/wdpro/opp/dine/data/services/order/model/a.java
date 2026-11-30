package com.disney.wdpro.opp.dine.data.services.order.model;

import java.io.Serializable;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class a implements Serializable {
    private static final long serialVersionUID = 1;
    private HashMap<Integer, Object> cartEntryDinePlanInfoHashMap;
    private LinkedHashMap<String, b> cartEntryHashMap;
    private HashMap<Integer, Object> cartEntryUserSelectionHashMap;
    private c facility;
    private int nextAvailableItemTrackerId;
    private String orderUuid = "";
    private Set<String> newAddedCartItems = new HashSet();

    public a() {
        f(null);
    }

    private void f(fy.a aVar) {
        this.orderUuid = UUID.randomUUID().toString();
        this.cartEntryHashMap = new LinkedHashMap<>();
        this.cartEntryDinePlanInfoHashMap = new HashMap<>();
        this.cartEntryUserSelectionHashMap = new HashMap<>();
        this.nextAvailableItemTrackerId = 1;
    }

    public Collection<b> a() {
        return this.cartEntryHashMap.values();
    }

    public c b() {
        return this.facility;
    }

    public String c() {
        return this.orderUuid;
    }

    public boolean d() {
        return false;
    }

    public boolean e() {
        return false;
    }
}
