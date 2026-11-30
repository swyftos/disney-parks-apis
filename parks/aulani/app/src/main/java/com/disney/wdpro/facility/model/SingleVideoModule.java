package com.disney.wdpro.facility.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nonnull;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class SingleVideoModule implements Serializable {
    private List<SingleVideoItem> singleVideoItems;

    @JsonCreator
    public SingleVideoModule(@JsonProperty("modules") List<SingleVideoItem> list) {
        if (list != null) {
            this.singleVideoItems = list;
        } else {
            this.singleVideoItems = Collections.emptyList();
        }
    }

    @Nonnull
    public List<SingleVideoItem> getSingleVideoItems() {
        return this.singleVideoItems;
    }
}
