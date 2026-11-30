package com.disney.wdpro.facility.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class SingleVideoModule implements Serializable {
    private List<SingleVideoItem> singleVideoItems;

    @JsonCreator
    public SingleVideoModule(@JsonProperty("modules") List<SingleVideoItem> list) {
        if (list != null) {
            this.singleVideoItems = list;
        } else {
            this.singleVideoItems = Collections.EMPTY_LIST;
        }
    }

    public List<SingleVideoItem> getSingleVideoItems() {
        return this.singleVideoItems;
    }
}
