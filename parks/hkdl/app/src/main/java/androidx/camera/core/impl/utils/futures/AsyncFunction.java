package androidx.camera.core.impl.utils.futures;

import com.google.common.util.concurrent.p;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@FunctionalInterface
public interface AsyncFunction<I, O> {
    p<O> apply(I i6) throws Exception;
}
