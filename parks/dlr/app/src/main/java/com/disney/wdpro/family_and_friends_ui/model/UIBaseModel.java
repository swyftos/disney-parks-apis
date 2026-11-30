package com.disney.wdpro.family_and_friends_ui.model;

import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/model/UIBaseModel;", "Landroid/os/Parcelable;", "describeContents", "", "Companion", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface UIBaseModel extends Parcelable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0007¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/model/UIBaseModel$Companion;", "", "<init>", "()V", "toByte", "", MimeTypesReaderMetKeys.MATCH_VALUE_ATTR, "", "toBoolean", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        @JvmStatic
        public final boolean toBoolean(byte value) {
            return value != 0;
        }

        @JvmStatic
        public final byte toByte(boolean value) {
            return value ? (byte) 1 : (byte) 0;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static int describeContents(@NotNull UIBaseModel uIBaseModel) {
            return UIBaseModel.super.describeContents();
        }
    }

    @JvmStatic
    static boolean toBoolean(byte b) {
        return INSTANCE.toBoolean(b);
    }

    @JvmStatic
    static byte toByte(boolean z) {
        return INSTANCE.toByte(z);
    }

    @Override // android.os.Parcelable
    default int describeContents() {
        return 0;
    }
}
