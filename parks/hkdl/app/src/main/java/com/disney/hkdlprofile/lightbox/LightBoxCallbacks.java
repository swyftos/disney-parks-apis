package com.disney.hkdlprofile.lightbox;

import java.io.Serializable;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/hkdlprofile/lightbox/LightBoxCallbacks;", "Ljava/io/Serializable;", "onSuccess", "", "onError", "onCancel", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface LightBoxCallbacks extends Serializable {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static boolean onCancel(LightBoxCallbacks lightBoxCallbacks) {
            return LightBoxCallbacks.super.onCancel();
        }

        @Deprecated
        public static boolean onError(LightBoxCallbacks lightBoxCallbacks) {
            return LightBoxCallbacks.super.onError();
        }

        @Deprecated
        public static boolean onSuccess(LightBoxCallbacks lightBoxCallbacks) {
            return LightBoxCallbacks.super.onSuccess();
        }
    }

    default boolean onCancel() {
        return true;
    }

    default boolean onError() {
        return true;
    }

    default boolean onSuccess() {
        return true;
    }
}
