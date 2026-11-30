package com.disney.wdpro.support.util;

import kotlin.Metadata;

/* JADX INFO: compiled from: ImageUtils.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/support/util/ImageCallback;", "", "onError", "", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onSuccess", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface ImageCallback {

    /* JADX INFO: compiled from: ImageUtils.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class DefaultImpls {
        public static void onError(ImageCallback imageCallback, Exception exc) {
        }

        public static void onSuccess(ImageCallback imageCallback) {
        }
    }

    void onError(Exception e);

    void onSuccess();
}
