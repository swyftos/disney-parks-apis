package com.baidu.location.pb;

import com.google.protobuf.micro.b;
import com.google.protobuf.micro.c;
import com.google.protobuf.micro.d;
import com.google.protobuf.micro.e;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class Loc extends e {
    public static final int X_FIELD_NUMBER = 1;
    public static final int Y_FIELD_NUMBER = 2;
    private boolean hasX;
    private boolean hasY;
    private int x_ = 0;
    private int y_ = 0;
    private int cachedSize = -1;

    public static Loc parseFrom(b bVar) throws IOException {
        return new Loc().m22mergeFrom(bVar);
    }

    public final Loc clear() {
        clearX();
        clearY();
        this.cachedSize = -1;
        return this;
    }

    public Loc clearX() {
        this.hasX = false;
        this.x_ = 0;
        return this;
    }

    public Loc clearY() {
        this.hasY = false;
        this.y_ = 0;
        return this;
    }

    public int getCachedSize() {
        if (this.cachedSize < 0) {
            getSerializedSize();
        }
        return this.cachedSize;
    }

    public int getSerializedSize() {
        int iH = hasX() ? c.h(1, getX()) : 0;
        if (hasY()) {
            iH += c.h(2, getY());
        }
        this.cachedSize = iH;
        return iH;
    }

    public int getX() {
        return this.x_;
    }

    public int getY() {
        return this.y_;
    }

    public boolean hasX() {
        return this.hasX;
    }

    public boolean hasY() {
        return this.hasY;
    }

    public final boolean isInitialized() {
        return true;
    }

    /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
    public Loc m22mergeFrom(b bVar) throws IOException {
        while (true) {
            int iU = bVar.u();
            if (iU == 0) {
                break;
            }
            if (iU == 8) {
                setX(bVar.j());
            } else if (iU == 16) {
                setY(bVar.j());
            } else if (!parseUnknownField(bVar, iU)) {
                break;
            }
        }
        return this;
    }

    public Loc setX(int i) {
        this.hasX = true;
        this.x_ = i;
        return this;
    }

    public Loc setY(int i) {
        this.hasY = true;
        this.y_ = i;
        return this;
    }

    public void writeTo(c cVar) throws IOException {
        if (hasX()) {
            cVar.I(1, getX());
        }
        if (hasY()) {
            cVar.I(2, getY());
        }
    }

    public static Loc parseFrom(byte[] bArr) throws d {
        return (Loc) new Loc().mergeFrom(bArr);
    }
}
