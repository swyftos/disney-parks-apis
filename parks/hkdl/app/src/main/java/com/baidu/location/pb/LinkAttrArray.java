package com.baidu.location.pb;

import com.google.protobuf.micro.b;
import com.google.protobuf.micro.c;
import com.google.protobuf.micro.d;
import com.google.protobuf.micro.e;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class LinkAttrArray extends e {
    public static final int GEO_ENCODE_FLAG_FIELD_NUMBER = 1;
    public static final int LINK_ATTRS_FIELD_NUMBER = 2;
    private boolean hasGeoEncodeFlag;
    private int geoEncodeFlag_ = 0;
    private List<LinkAttrt> linkAttrs_ = Collections.EMPTY_LIST;
    private int cachedSize = -1;

    public static LinkAttrArray parseFrom(b bVar) throws IOException {
        return new LinkAttrArray().m20mergeFrom(bVar);
    }

    public LinkAttrArray addLinkAttrs(LinkAttrt linkAttrt) {
        if (linkAttrt == null) {
            return this;
        }
        if (this.linkAttrs_.isEmpty()) {
            this.linkAttrs_ = new ArrayList();
        }
        this.linkAttrs_.add(linkAttrt);
        return this;
    }

    public final LinkAttrArray clear() {
        clearGeoEncodeFlag();
        clearLinkAttrs();
        this.cachedSize = -1;
        return this;
    }

    public LinkAttrArray clearGeoEncodeFlag() {
        this.hasGeoEncodeFlag = false;
        this.geoEncodeFlag_ = 0;
        return this;
    }

    public LinkAttrArray clearLinkAttrs() {
        this.linkAttrs_ = Collections.EMPTY_LIST;
        return this;
    }

    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public int getGeoEncodeFlag() {
        return this.geoEncodeFlag_;
    }

    public LinkAttrt getLinkAttrs(int i) {
        return this.linkAttrs_.get(i);
    }

    public int getLinkAttrsCount() {
        return this.linkAttrs_.size();
    }

    public List<LinkAttrt> getLinkAttrsList() {
        return this.linkAttrs_;
    }

    public int getSerializedSize() {
        int iU = hasGeoEncodeFlag() ? c.u(1, getGeoEncodeFlag()) : 0;
        Iterator<LinkAttrt> it = getLinkAttrsList().iterator();
        while (it.hasNext()) {
            iU += c.l(2, it.next());
        }
        this.cachedSize = iU;
        return iU;
    }

    public boolean hasGeoEncodeFlag() {
        return this.hasGeoEncodeFlag;
    }

    public final boolean isInitialized() {
        Iterator<LinkAttrt> it = getLinkAttrsList().iterator();
        while (it.hasNext()) {
            if (!it.next().isInitialized()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public LinkAttrArray m20mergeFrom(b bVar) throws IOException {
        while (true) {
            int iU = bVar.u();
            if (iU == 0) {
                break;
            }
            if (iU == 8) {
                setGeoEncodeFlag(bVar.v());
            } else if (iU == 18) {
                LinkAttrt linkAttrt = new LinkAttrt();
                bVar.l(linkAttrt);
                addLinkAttrs(linkAttrt);
            } else if (!parseUnknownField(bVar, iU)) {
                break;
            }
        }
        return this;
    }

    public LinkAttrArray setGeoEncodeFlag(int i) {
        this.hasGeoEncodeFlag = true;
        this.geoEncodeFlag_ = i;
        return this;
    }

    public LinkAttrArray setLinkAttrs(int i, LinkAttrt linkAttrt) {
        if (linkAttrt == null) {
            return this;
        }
        this.linkAttrs_.set(i, linkAttrt);
        return this;
    }

    public void writeTo(c cVar) throws IOException {
        if (hasGeoEncodeFlag()) {
            cVar.a0(1, getGeoEncodeFlag());
        }
        Iterator<LinkAttrt> it = getLinkAttrsList().iterator();
        while (it.hasNext()) {
            cVar.M(2, it.next());
        }
    }

    public static LinkAttrArray parseFrom(byte[] bArr) throws d {
        return (LinkAttrArray) new LinkAttrArray().mergeFrom(bArr);
    }
}
