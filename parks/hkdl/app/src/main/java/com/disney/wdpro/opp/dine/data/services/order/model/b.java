package com.disney.wdpro.opp.dine.data.services.order.model;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class b implements Serializable {
    private static final long serialVersionUID = 1;
    private final String categoryId;
    private final String id;
    private final boolean isFeaturedItem;
    private final int itemTrackerId;
    private String linkedParentCartEntryId;
    private String linkedUpsellCartEntryId;
    private final HashMap<String, Object> modifierHashMap;
    private final String paymentType;
    private final HashMap<String, Object> promoHashMap;

    public String a() {
        return this.linkedParentCartEntryId;
    }

    public String b() {
        return this.linkedUpsellCartEntryId;
    }

    public HashMap<String, Object> c() {
        return this.modifierHashMap;
    }

    public f d() {
        return null;
    }

    public HashMap<String, Object> e() {
        return this.promoHashMap;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        d();
        bVar.d();
        if (!hy.a.a(this.modifierHashMap, bVar.c()) || !hy.a.a(this.promoHashMap, bVar.e())) {
            return false;
        }
        String str = this.linkedParentCartEntryId;
        if (str != null ? !str.equals(bVar.linkedParentCartEntryId) : bVar.a() != null) {
            return false;
        }
        String str2 = this.linkedUpsellCartEntryId;
        if (str2 != null ? !str2.equals(bVar.linkedUpsellCartEntryId) : bVar.b() != null) {
            return false;
        }
        String str3 = this.categoryId;
        if (str3 != null ? str3.equals(bVar.categoryId) : bVar.categoryId == null) {
            return this.isFeaturedItem == bVar.isFeaturedItem;
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.id, Integer.valueOf(this.itemTrackerId), null, this.modifierHashMap, this.promoHashMap, this.paymentType, this.linkedUpsellCartEntryId, this.linkedParentCartEntryId, this.categoryId, Boolean.valueOf(this.isFeaturedItem));
    }
}
