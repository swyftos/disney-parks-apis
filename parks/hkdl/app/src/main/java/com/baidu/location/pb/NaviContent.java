package com.baidu.location.pb;

import com.google.protobuf.micro.a;
import com.google.protobuf.micro.b;
import com.google.protobuf.micro.c;
import com.google.protobuf.micro.d;
import com.google.protobuf.micro.e;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class NaviContent extends e {
    public static final int CTL_FIELD_NUMBER = 4;
    public static final int ETA_FIELD_NUMBER = 5;
    public static final int INFO_FIELD_NUMBER = 3;
    public static final int OUTTYPE_FIELD_NUMBER = 2;
    public static final int OUT_FIELD_NUMBER = 1;
    public static final int VUI_FIELD_NUMBER = 6;
    private int cachedSize;
    private a ctl_;
    private a eta_;
    private boolean hasCtl;
    private boolean hasEta;
    private boolean hasInfo;
    private boolean hasOut;
    private boolean hasOuttype;
    private boolean hasVui;
    private a info_;
    private a out_;
    private String outtype_;
    private a vui_;

    public NaviContent() {
        a aVar = a.c;
        this.out_ = aVar;
        this.outtype_ = "";
        this.info_ = aVar;
        this.ctl_ = aVar;
        this.eta_ = aVar;
        this.vui_ = aVar;
        this.cachedSize = -1;
    }

    public static NaviContent parseFrom(b bVar) throws IOException {
        return new NaviContent().m24mergeFrom(bVar);
    }

    public final NaviContent clear() {
        clearOut();
        clearOuttype();
        clearInfo();
        clearCtl();
        clearEta();
        clearVui();
        this.cachedSize = -1;
        return this;
    }

    public NaviContent clearCtl() {
        this.hasCtl = false;
        this.ctl_ = a.c;
        return this;
    }

    public NaviContent clearEta() {
        this.hasEta = false;
        this.eta_ = a.c;
        return this;
    }

    public NaviContent clearInfo() {
        this.hasInfo = false;
        this.info_ = a.c;
        return this;
    }

    public NaviContent clearOut() {
        this.hasOut = false;
        this.out_ = a.c;
        return this;
    }

    public NaviContent clearOuttype() {
        this.hasOuttype = false;
        this.outtype_ = "";
        return this;
    }

    public NaviContent clearVui() {
        this.hasVui = false;
        this.vui_ = a.c;
        return this;
    }

    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public a getCtl() {
        return this.ctl_;
    }

    public a getEta() {
        return this.eta_;
    }

    public a getInfo() {
        return this.info_;
    }

    public a getOut() {
        return this.out_;
    }

    public String getOuttype() {
        return this.outtype_;
    }

    public int getSerializedSize() {
        int iD = hasOut() ? c.d(1, getOut()) : 0;
        if (hasOuttype()) {
            iD += c.r(2, getOuttype());
        }
        if (hasInfo()) {
            iD += c.d(3, getInfo());
        }
        if (hasCtl()) {
            iD += c.d(4, getCtl());
        }
        if (hasEta()) {
            iD += c.d(5, getEta());
        }
        if (hasVui()) {
            iD += c.d(6, getVui());
        }
        this.cachedSize = iD;
        return iD;
    }

    public a getVui() {
        return this.vui_;
    }

    public boolean hasCtl() {
        return this.hasCtl;
    }

    public boolean hasEta() {
        return this.hasEta;
    }

    public boolean hasInfo() {
        return this.hasInfo;
    }

    public boolean hasOut() {
        return this.hasOut;
    }

    public boolean hasOuttype() {
        return this.hasOuttype;
    }

    public boolean hasVui() {
        return this.hasVui;
    }

    public final boolean isInitialized() {
        return true;
    }

    /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public NaviContent m24mergeFrom(b bVar) throws IOException {
        while (true) {
            int iU = bVar.u();
            if (iU == 0) {
                break;
            }
            if (iU == 10) {
                setOut(bVar.h());
            } else if (iU == 18) {
                setOuttype(bVar.t());
            } else if (iU == 26) {
                setInfo(bVar.h());
            } else if (iU == 34) {
                setCtl(bVar.h());
            } else if (iU == 42) {
                setEta(bVar.h());
            } else if (iU == 50) {
                setVui(bVar.h());
            } else if (!parseUnknownField(bVar, iU)) {
                break;
            }
        }
        return this;
    }

    public NaviContent setCtl(a aVar) {
        this.hasCtl = true;
        this.ctl_ = aVar;
        return this;
    }

    public NaviContent setEta(a aVar) {
        this.hasEta = true;
        this.eta_ = aVar;
        return this;
    }

    public NaviContent setInfo(a aVar) {
        this.hasInfo = true;
        this.info_ = aVar;
        return this;
    }

    public NaviContent setOut(a aVar) {
        this.hasOut = true;
        this.out_ = aVar;
        return this;
    }

    public NaviContent setOuttype(String str) {
        this.hasOuttype = true;
        this.outtype_ = str;
        return this;
    }

    public NaviContent setVui(a aVar) {
        this.hasVui = true;
        this.vui_ = aVar;
        return this;
    }

    public void writeTo(c cVar) throws IOException {
        if (hasOut()) {
            cVar.E(1, getOut());
        }
        if (hasOuttype()) {
            cVar.X(2, getOuttype());
        }
        if (hasInfo()) {
            cVar.E(3, getInfo());
        }
        if (hasCtl()) {
            cVar.E(4, getCtl());
        }
        if (hasEta()) {
            cVar.E(5, getEta());
        }
        if (hasVui()) {
            cVar.E(6, getVui());
        }
    }

    public static NaviContent parseFrom(byte[] bArr) throws d {
        return (NaviContent) new NaviContent().mergeFrom(bArr);
    }
}
