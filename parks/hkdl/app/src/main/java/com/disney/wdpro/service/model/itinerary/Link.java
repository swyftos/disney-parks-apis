package com.disney.wdpro.service.model.itinerary;

import com.disney.wdpro.service.dto.LinkDTO;
import com.google.common.base.l;
import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class Link implements Serializable {
    private static final long serialVersionUID = -2435236137012402666L;
    private final String href;
    private final String id;
    private final Date until;

    public static class Builder {
        private String href;
        private String id;
        private Date until;

        public Builder() {
        }

        public Link build() {
            return new Link(this);
        }

        public Builder href(String str) {
            this.href = str;
            return this;
        }

        public Builder id(String str) {
            this.id = str;
            return this;
        }

        public Builder until(Date date) {
            this.until = date;
            return this;
        }

        public Builder(LinkDTO linkDTO) {
            if (linkDTO.getId().d()) {
                this.id = (String) linkDTO.getId().c();
            }
            this.href = linkDTO.getHref();
            if (linkDTO.getUntil().d()) {
                this.until = (Date) linkDTO.getUntil().c();
            }
        }
    }

    public static Map<String, Link> setLinks(Map<String, LinkDTO> map) {
        final HashMap map2 = new HashMap();
        if (map != null) {
            map.forEach(new BiConsumer() { // from class: com.disney.wdpro.service.model.itinerary.e
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    map2.put((String) obj, new Link.Builder((LinkDTO) obj2).build());
                }
            });
        }
        return map2;
    }

    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Link link = (Link) obj;
        return l.a(getId(), link.getId()) && l.a(getHref(), link.getHref()) && l.a(getUntil(), link.getUntil());
    }

    public String getHref() {
        return this.href;
    }

    public String getId() {
        return this.id;
    }

    public Date getUntil() {
        return this.until;
    }

    public int hashCode() {
        return l.b(new Object[]{getHref(), getHref()});
    }

    private Link(Builder builder) {
        this.id = builder.id;
        this.href = builder.href;
        this.until = builder.until;
    }
}
