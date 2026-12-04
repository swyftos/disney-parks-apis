package jp.tokyodisneyresort.portalapp.domain.data;

import Ea.b;
import io.realm.AbstractC1490c0;
import io.realm.V1;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: EntryRequestOfferOption.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u0001:\u0001\u0011B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\b\"\u0004\b\u0014\u0010\u0015R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0017\u0010\b\"\u0004\b\u0018\u0010\u0015R(\u0010\u001f\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u00198V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestOfferOption;", "Lio/realm/c0;", "", "message", "typeEnumValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "Zm", "setMessage", "(Ljava/lang/String;)V", "b", "bn", "setTypeEnumValue", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestOfferOption$a;", "value", "an", "()Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestOfferOption$a;", "setTypeEnum", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestOfferOption$a;)V", "typeEnum", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class EntryRequestOfferOption extends AbstractC1490c0 implements V1 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("message")
    private String message;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("type")
    private String typeEnumValue;

    /* JADX INFO: compiled from: EntryRequestOfferOption.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u0007j\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestOfferOption$a;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/String;", "b", "c", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum a {
        ENTRY_REQUEST_VENUE("ENTRY_REQUEST_VENUE"),
        MOBILE("MOBILE");

        private static final /* synthetic */ Ea.a e = b.a(a());

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final String value;

        a(String str) {
            this.value = str;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.value;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public EntryRequestOfferOption() {
        String str = null;
        this(str, str, 3, str);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void Mb(String str) {
        this.typeEnumValue = str;
    }

    /* JADX INFO: renamed from: Ti, reason: from getter */
    public String getTypeEnumValue() {
        return this.typeEnumValue;
    }

    /* JADX INFO: renamed from: X1, reason: from getter */
    public String getMessage() {
        return this.message;
    }

    public String Zm() {
        return getMessage();
    }

    public a an() {
        for (a aVar : a.values()) {
            if (t.a(aVar.getValue(), bn())) {
                return aVar;
            }
        }
        return null;
    }

    public String bn() {
        return getTypeEnumValue();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EntryRequestOfferOption)) {
            return false;
        }
        EntryRequestOfferOption entryRequestOfferOption = (EntryRequestOfferOption) other;
        return t.a(Zm(), entryRequestOfferOption.Zm()) && t.a(bn(), entryRequestOfferOption.bn());
    }

    public int hashCode() {
        return ((Zm() == null ? 0 : Zm().hashCode()) * 31) + (bn() != null ? bn().hashCode() : 0);
    }

    public void j2(String str) {
        this.message = str;
    }

    public String toString() {
        return "EntryRequestOfferOption(message=" + Zm() + ", typeEnumValue=" + bn() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ EntryRequestOfferOption(String str, String str2, int i, k kVar) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EntryRequestOfferOption(String str, String str2) {
        if (this instanceof o) {
            ((o) this).Ki();
        }
        j2(str);
        Mb(str2);
    }
}
