package com.disney.wdpro.photopass.services.cb;

import com.google.ar.core.ImageMetadata;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/photopass/services/cb/CBDocumentEnvironment;", "", "<init>", "(Ljava/lang/String;I)V", "DEV", "FORMAL_DSCRIBE", "Companion", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
@SourceDebugExtension({"SMAP\nCBDocumentEnvironment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBDocumentEnvironment.kt\ncom/disney/wdpro/photopass/services/cb/CBDocumentEnvironment\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,36:1\n11561#2:37\n11896#2,3:38\n*S KotlinDebug\n*F\n+ 1 CBDocumentEnvironment.kt\ncom/disney/wdpro/photopass/services/cb/CBDocumentEnvironment\n*L\n26#1:37\n26#1:38,3\n*E\n"})
public enum CBDocumentEnvironment {
    DEV,
    FORMAL_DSCRIBE;


    @NotNull
    private static final String DEV_DOCUMENT_CHARACTER = "-dev";

    @NotNull
    private static final List<String> values;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0002J\u001a\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/photopass/services/cb/CBDocumentEnvironment$Companion;", "", "<init>", "()V", "DEV_DOCUMENT_CHARACTER", "", "from", "Lcom/disney/wdpro/photopass/services/cb/CBDocumentEnvironment;", "stateName", "values", "", "getValues", "()Ljava/util/List;", "formatDocumentName", "docName", "Lcom/disney/wdpro/photopass/services/cb/CBDocumentName;", "urlParam", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
    @SourceDebugExtension({"SMAP\nCBDocumentEnvironment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBDocumentEnvironment.kt\ncom/disney/wdpro/photopass/services/cb/CBDocumentEnvironment$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,36:1\n1400#2,2:37\n*S KotlinDebug\n*F\n+ 1 CBDocumentEnvironment.kt\ncom/disney/wdpro/photopass/services/cb/CBDocumentEnvironment$Companion\n*L\n19#1:37,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ String formatDocumentName$default(Companion companion, CBDocumentName cBDocumentName, String str, int i, Object obj) {
            if ((i & 2) != 0) {
                str = null;
            }
            return companion.formatDocumentName(cBDocumentName, str);
        }

        private final CBDocumentEnvironment from(String stateName) {
            CBDocumentEnvironment cBDocumentEnvironment;
            CBDocumentEnvironment[] cBDocumentEnvironmentArrValues = CBDocumentEnvironment.values();
            int length = cBDocumentEnvironmentArrValues.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    cBDocumentEnvironment = null;
                    break;
                }
                cBDocumentEnvironment = cBDocumentEnvironmentArrValues[i];
                if (Intrinsics.areEqual(cBDocumentEnvironment.name(), stateName)) {
                    break;
                }
                i++;
            }
            if (cBDocumentEnvironment != null) {
                return cBDocumentEnvironment;
            }
            throw new IllegalArgumentException("The " + stateName + " doesn't correspond to any of the CBDocumentEnvironment enum values");
        }

        @NotNull
        public final String formatDocumentName(@NotNull CBDocumentName docName, @Nullable String urlParam) {
            Intrinsics.checkNotNullParameter(docName, "docName");
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(docName.getDocName(), Arrays.copyOf(new Object[]{urlParam}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }

        @NotNull
        public final List<String> getValues() {
            return CBDocumentEnvironment.values;
        }

        private Companion() {
        }
    }

    static {
        CBDocumentEnvironment[] cBDocumentEnvironmentArrValues = values();
        ArrayList arrayList = new ArrayList(cBDocumentEnvironmentArrValues.length);
        for (CBDocumentEnvironment cBDocumentEnvironment : cBDocumentEnvironmentArrValues) {
            arrayList.add(cBDocumentEnvironment.name());
        }
        values = arrayList;
    }

    @NotNull
    public static EnumEntries<CBDocumentEnvironment> getEntries() {
        return $ENTRIES;
    }
}
