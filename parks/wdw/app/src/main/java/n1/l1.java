package n1;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.mime.MimeTypes;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0080\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0017\b\u0002\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcl0/l1;", "", "", "", MimeTypesReaderMetKeys.MATCH_VALUE_ATTR, "<init>", "(Ljava/lang/String;ILjava/util/List;)V", "Ljava/util/List;", "getValue", "()Ljava/util/List;", "Companion", "a", "CSV", "TEXT", "EXCEL", "WORD", "XML", "PDF", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSupportedFileType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SupportedFileType.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/common/SupportedFileType\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,50:1\n10468#2:51\n10890#2,5:52\n37#3,2:57\n*S KotlinDebug\n*F\n+ 1 SupportedFileType.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/common/SupportedFileType\n*L\n45#1:51\n45#1:52,5\n45#1:57,2\n*E\n"})
public enum l1 {
    CSV(CollectionsKt.listOf(new String[]{"text/csv", "application/csv", "application/x-csv", "text/comma-separated-values", "text/x-comma-separated-values"})),
    TEXT(CollectionsKt.listOf(MimeTypes.PLAIN_TEXT)),
    EXCEL(CollectionsKt.listOf(new String[]{"application/vnd.ms-excel", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"})),
    WORD(CollectionsKt.listOf(new String[]{"application/msword", "application/doc", "application/ms-doc", "application/vnd.openxmlformats-officedocument.wordprocessingml.document"})),
    XML(CollectionsKt.listOf(new String[]{MimeTypes.XML, "text/xml"})),
    PDF(CollectionsKt.listOf(new String[]{"application/pdf", "application/x-pdf"}));


    @NotNull
    private static final String[] flatMapValues;

    @NotNull
    private final List<String> value;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: cl0.l1$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcl0/l1$a;", "", "<init>", "()V", "", MimeTypesReaderMetKeys.MATCH_VALUE_ATTR, "Lcl0/l1;", "a", "(Ljava/lang/String;)Lcl0/l1;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSupportedFileType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SupportedFileType.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/common/SupportedFileType$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,50:1\n1400#2,2:51\n*S KotlinDebug\n*F\n+ 1 SupportedFileType.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/common/SupportedFileType$Companion\n*L\n47#1:51,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final l1 a(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
            for (l1 l1Var : l1.values()) {
                if (l1Var.getValue().contains(value)) {
                    return l1Var;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    static {
        l1[] l1VarArrValues = values();
        ArrayList arrayList = new ArrayList();
        for (l1 l1Var : l1VarArrValues) {
            CollectionsKt.addAll(arrayList, l1Var.value);
        }
        flatMapValues = (String[]) arrayList.toArray(new String[0]);
    }

    l1(List list) {
        this.value = list;
    }

    @NotNull
    public static EnumEntries<l1> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final List<String> getValue() {
        return this.value;
    }
}
