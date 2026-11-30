package com.disney.wdpro.photopasslib.config;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/photopasslib/config/PhotoPassSecretSampleAppConfig;", "", "<init>", "()V", "PreferenceKeyDocument", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PhotoPassSecretSampleAppConfig {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/photopasslib/config/PhotoPassSecretSampleAppConfig$PreferenceKeyDocument;", "", "<init>", "(Ljava/lang/String;I)V", "PHOTOPASS_DOC", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum PreferenceKeyDocument {
        PHOTOPASS_DOC;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<PreferenceKeyDocument> getEntries() {
            return $ENTRIES;
        }
    }
}
