package com.baidu.platform.comapi.bmsdk;

import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.platform.comapi.bmsdk.ui.BmBaseUI;
import java.util.ArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class BmLayer extends BmObject {
    private ArrayList<BmDrawItem> a;
    private c b;
    private long c;
    private final Object d;

    public BmLayer() {
        super(1, nativeCreate());
        this.a = new ArrayList<>();
        this.b = null;
        this.c = 0L;
        this.d = new Object();
    }

    private static native boolean nativeAddDrawItem(long j, long j2);

    private static native boolean nativeAddDrawItemAbove(long j, long j2, long j3);

    private static native boolean nativeAddDrawItemBelow(long j, long j2, long j3);

    private static native boolean nativeAddDrawItemByZIndex(long j, long j2, int i);

    private static native boolean nativeClearDrawItems(long j);

    private static native boolean nativeCommitUpdate(long j);

    private static native long nativeCreate();

    private static native Bundle nativeGetDrawItemRect(long j, int i, int i2, int i3, int i4);

    private static native long nativeGetLayerId(long j);

    private static native boolean nativeHandleClick(long j, int i, int i2, int i3, long[] jArr);

    private static native boolean nativeRemoveDrawItem(long j, long j2);

    private static native boolean nativeSDKHandleClick(long j, int i, int i2, int i3, long[] jArr, Bundle bundle);

    private static native boolean nativeSetClickable(long j, boolean z);

    private static native boolean nativeSetCollideByArea(long j, boolean z);

    private static native boolean nativeSetCollisionBaseMap(long j, boolean z);

    private static native boolean nativeSetShowLevel(long j, int i, int i2);

    private static native boolean nativeSetVisibility(long j, int i);

    private static native boolean nativeUpdateDrawItemZIndex(long j, long j2, int i);

    public boolean a(BmDrawItem bmDrawItem, int i) {
        synchronized (this.d) {
            this.a.add(bmDrawItem);
        }
        return nativeAddDrawItemByZIndex(getNativeInstance(), bmDrawItem.getNativeInstance(), i);
    }

    public boolean b() {
        return nativeCommitUpdate(getNativeInstance());
    }

    public long c() {
        if (this.c == 0) {
            this.c = nativeGetLayerId(getNativeInstance());
        }
        return this.c;
    }

    public BmLayer(boolean z) {
        super(1, nativeCreate());
        this.a = new ArrayList<>();
        this.b = null;
        this.c = 0L;
        this.d = new Object();
        nativeSetCollisionBaseMap(getNativeInstance(), z);
    }

    public boolean a(String str, BmDrawItem bmDrawItem) {
        long j;
        synchronized (this.d) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    int size = this.a.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            j = 0;
                            break;
                        }
                        if (str.equals(this.a.get(i).getName())) {
                            long nativeInstance = this.a.get(i).getNativeInstance();
                            this.a.add(i + 1, bmDrawItem);
                            j = nativeInstance;
                            break;
                        }
                        i++;
                    }
                } else {
                    j = 0;
                    break;
                }
                if (j == 0) {
                    this.a.add(bmDrawItem);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return nativeAddDrawItemAbove(getNativeInstance(), j, bmDrawItem.getNativeInstance());
    }

    public boolean a(BmDrawItem bmDrawItem) {
        if (bmDrawItem == null) {
            return false;
        }
        synchronized (this.d) {
            try {
                if (!this.a.contains(bmDrawItem)) {
                    return false;
                }
                this.a.remove(bmDrawItem);
                return nativeRemoveDrawItem(getNativeInstance(), bmDrawItem.getNativeInstance());
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean a() {
        synchronized (this.d) {
            this.a.clear();
        }
        return nativeClearDrawItems(getNativeInstance());
    }

    public BmDrawItem a(String str) {
        synchronized (this.d) {
            try {
                for (BmDrawItem bmDrawItem : this.a) {
                    if (!str.isEmpty() && bmDrawItem.getName().equals(str)) {
                        return bmDrawItem;
                    }
                }
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean a(BmDrawItem bmDrawItem, short s) {
        return nativeUpdateDrawItemZIndex(getNativeInstance(), bmDrawItem.getNativeInstance(), s);
    }

    public BmDrawItem a(int i, int i2, int i3) {
        long[] jArr = {0, 0, -1};
        if (!nativeSDKHandleClick(getNativeInstance(), i, i2, i3, jArr, new Bundle()) || this.b == null) {
            return null;
        }
        long j = jArr[0];
        if (j == 0) {
            return null;
        }
        synchronized (this.d) {
            for (int i4 = 0; i4 < this.a.size(); i4++) {
                try {
                    BmDrawItem bmDrawItem = this.a.get(i4);
                    if (bmDrawItem.getNativeInstance() == j) {
                        return bmDrawItem;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0062  */
    public boolean a(int i, int i2, int i3, boolean z, boolean z2) {
        BmBaseUI bmBaseUIB;
        long[] jArr = {0, 0, -1};
        Bundle bundle = new Bundle();
        boolean zNativeSDKHandleClick = nativeSDKHandleClick(getNativeInstance(), i, i2, i3, jArr, bundle);
        if (zNativeSDKHandleClick && this.b != null) {
            long j = jArr[0];
            if (j != 0) {
                synchronized (this.d) {
                    for (int i4 = 0; i4 < this.a.size(); i4++) {
                        try {
                            BmDrawItem bmDrawItem = this.a.get(i4);
                            if (bmDrawItem.getNativeInstance() == j) {
                                long j2 = jArr[1];
                                if (j2 == 0) {
                                    bmBaseUIB = null;
                                } else if (bmDrawItem instanceof BmBaseMarker) {
                                    bmBaseUIB = ((BmBaseMarker) bmDrawItem).b(j2);
                                } else if (bmDrawItem instanceof Bm3DModel) {
                                    bmBaseUIB = ((Bm3DModel) bmDrawItem).b(j2);
                                } else {
                                    bmBaseUIB = null;
                                }
                                if (bundle.containsKey("hole_index")) {
                                    bmDrawItem.a(bundle.getInt("hole_index"));
                                }
                                if (bundle.containsKey("multipoint_index")) {
                                    ((BmMultiPoint) bmDrawItem).e(bundle.getInt("multipoint_index"));
                                }
                                if (!z) {
                                    if (bmBaseUIB != null) {
                                        this.b.a(bmDrawItem, bmBaseUIB);
                                        break;
                                    }
                                    this.b.a(bmDrawItem);
                                    break;
                                }
                                if (!z2) {
                                    break;
                                }
                                if (bmBaseUIB != null) {
                                    this.b.a(bmDrawItem, bmBaseUIB);
                                    break;
                                }
                                this.b.a(bmDrawItem);
                                break;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                return zNativeSDKHandleClick;
            }
        }
        return zNativeSDKHandleClick;
    }

    public void a(c cVar) {
        this.b = cVar;
    }
}
