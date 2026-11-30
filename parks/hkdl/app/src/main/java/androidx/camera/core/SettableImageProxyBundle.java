package androidx.camera.core;

import android.util.SparseArray;
import androidx.camera.core.impl.ImageProxyBundle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
final class SettableImageProxyBundle implements ImageProxyBundle {
    private final List<Integer> mCaptureIdList;
    private String mTagBundleKey;
    final Object mLock = new Object();
    final SparseArray<androidx.concurrent.futures.c.a<ImageProxy>> mCompleters = new SparseArray<>();
    private final SparseArray<com.google.common.util.concurrent.p<ImageProxy>> mFutureResults = new SparseArray<>();
    private final List<ImageProxy> mOwnedImageProxies = new ArrayList();
    private boolean mClosed = false;

    SettableImageProxyBundle(List<Integer> list, String str) {
        this.mCaptureIdList = list;
        this.mTagBundleKey = str;
        setup();
    }

    private void setup() {
        synchronized (this.mLock) {
            try {
                Iterator<Integer> it = this.mCaptureIdList.iterator();
                while (it.hasNext()) {
                    final int iIntValue = it.next().intValue();
                    this.mFutureResults.put(iIntValue, androidx.concurrent.futures.c.a(new androidx.concurrent.futures.c.InterfaceC0086c<ImageProxy>() { // from class: androidx.camera.core.SettableImageProxyBundle.1
                        @Override // androidx.concurrent.futures.c.InterfaceC0086c
                        public Object attachCompleter(androidx.concurrent.futures.c.a<ImageProxy> aVar) {
                            synchronized (SettableImageProxyBundle.this.mLock) {
                                SettableImageProxyBundle.this.mCompleters.put(iIntValue, aVar);
                            }
                            return "getImageProxy(id: " + iIntValue + ")";
                        }
                    }));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void addImageProxy(ImageProxy imageProxy) {
        synchronized (this.mLock) {
            try {
                if (this.mClosed) {
                    return;
                }
                Integer tag = imageProxy.getImageInfo().getTagBundle().getTag(this.mTagBundleKey);
                if (tag == null) {
                    throw new IllegalArgumentException("CaptureId is null.");
                }
                androidx.concurrent.futures.c.a<ImageProxy> aVar = this.mCompleters.get(tag.intValue());
                if (aVar != null) {
                    this.mOwnedImageProxies.add(imageProxy);
                    aVar.c(imageProxy);
                } else {
                    throw new IllegalArgumentException("ImageProxyBundle does not contain this id: " + tag);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void close() {
        synchronized (this.mLock) {
            try {
                if (this.mClosed) {
                    return;
                }
                Iterator<ImageProxy> it = this.mOwnedImageProxies.iterator();
                while (it.hasNext()) {
                    it.next().close();
                }
                this.mOwnedImageProxies.clear();
                this.mFutureResults.clear();
                this.mCompleters.clear();
                this.mClosed = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.core.impl.ImageProxyBundle
    public List<Integer> getCaptureIds() {
        return Collections.unmodifiableList(this.mCaptureIdList);
    }

    @Override // androidx.camera.core.impl.ImageProxyBundle
    public com.google.common.util.concurrent.p<ImageProxy> getImageProxy(int i6) {
        com.google.common.util.concurrent.p<ImageProxy> pVar;
        synchronized (this.mLock) {
            try {
                if (this.mClosed) {
                    throw new IllegalStateException("ImageProxyBundle already closed.");
                }
                pVar = this.mFutureResults.get(i6);
                if (pVar == null) {
                    throw new IllegalArgumentException("ImageProxyBundle does not contain this id: " + i6);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return pVar;
    }

    void reset() {
        synchronized (this.mLock) {
            try {
                if (this.mClosed) {
                    return;
                }
                Iterator<ImageProxy> it = this.mOwnedImageProxies.iterator();
                while (it.hasNext()) {
                    it.next().close();
                }
                this.mOwnedImageProxies.clear();
                this.mFutureResults.clear();
                this.mCompleters.clear();
                setup();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
