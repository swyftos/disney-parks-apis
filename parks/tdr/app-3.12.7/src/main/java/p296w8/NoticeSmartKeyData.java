package p296w8;

import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.realm.SmartKeyRealmObject;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: w8.v3, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: BaseScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0015\u0010\u0014¨\u0006\u0016"}, d2 = {"Lw8/v3;", "", "", "Ljp/tokyodisneyresort/portalapp/domain/realm/SmartKeyRealmObject;", "attentionClearedSmartKeyDataList", "preCheckInSmartKeyDataList", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "b", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class NoticeSmartKeyData {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<SmartKeyRealmObject> attentionClearedSmartKeyDataList;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<SmartKeyRealmObject> preCheckInSmartKeyDataList;

    /* JADX WARN: Multi-variable type inference failed */
    public NoticeSmartKeyData(List<? extends SmartKeyRealmObject> attentionClearedSmartKeyDataList, List<? extends SmartKeyRealmObject> preCheckInSmartKeyDataList) {
        C4448t.f(attentionClearedSmartKeyDataList, "attentionClearedSmartKeyDataList");
        C4448t.f(preCheckInSmartKeyDataList, "preCheckInSmartKeyDataList");
        this.attentionClearedSmartKeyDataList = attentionClearedSmartKeyDataList;
        this.preCheckInSmartKeyDataList = preCheckInSmartKeyDataList;
    }

    public final List<SmartKeyRealmObject> a() {
        return this.attentionClearedSmartKeyDataList;
    }

    public final List<SmartKeyRealmObject> b() {
        return this.preCheckInSmartKeyDataList;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NoticeSmartKeyData)) {
            return false;
        }
        NoticeSmartKeyData noticeSmartKeyData = (NoticeSmartKeyData) other;
        return C4448t.a(this.attentionClearedSmartKeyDataList, noticeSmartKeyData.attentionClearedSmartKeyDataList) && C4448t.a(this.preCheckInSmartKeyDataList, noticeSmartKeyData.preCheckInSmartKeyDataList);
    }

    public int hashCode() {
        return (this.attentionClearedSmartKeyDataList.hashCode() * 31) + this.preCheckInSmartKeyDataList.hashCode();
    }

    public String toString() {
        return "NoticeSmartKeyData(attentionClearedSmartKeyDataList=" + this.attentionClearedSmartKeyDataList + ", preCheckInSmartKeyDataList=" + this.preCheckInSmartKeyDataList + ")";
    }
}
