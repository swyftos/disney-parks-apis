package com.disney.wdpro.android.mdx.application.di;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.photopasslib.di.MdxPhotopassComponent;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/android/mdx/application/di/p7;", C4Constants.LogDomain.DEFAULT, "Lcom/disney/wdpro/android/mdx/application/di/n9;", "s", "()Lcom/disney/wdpro/android/mdx/application/di/n9;", "Lcom/disney/wdpro/photopasslib/di/MdxPhotopassComponent;", "getMdxPhotoPassComponent", "()Lcom/disney/wdpro/photopasslib/di/MdxPhotopassComponent;", "wdw-bundle-8.26.1-unsigned_20261022.2_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface p7 {
    @NotNull
    MdxPhotopassComponent getMdxPhotoPassComponent();

    @NotNull
    n9 s();
}
