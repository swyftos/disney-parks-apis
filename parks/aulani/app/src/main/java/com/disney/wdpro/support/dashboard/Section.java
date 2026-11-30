package com.disney.wdpro.support.dashboard;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: models.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/support/dashboard/Section;", "", "title", "Lcom/disney/wdpro/support/dashboard/Text;", AppMeasurementSdk.ConditionalUserProperty.VALUE, "(Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;)V", "getTitle", "()Lcom/disney/wdpro/support/dashboard/Text;", "getValue", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class Section {
    private final Text title;
    private final Text value;

    public static /* synthetic */ Section copy$default(Section section, Text text, Text text2, int i, Object obj) {
        if ((i & 1) != 0) {
            text = section.title;
        }
        if ((i & 2) != 0) {
            text2 = section.value;
        }
        return section.copy(text, text2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Text getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Text getValue() {
        return this.value;
    }

    public final Section copy(Text title, Text value) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(value, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        return new Section(title, value);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Section)) {
            return false;
        }
        Section section = (Section) other;
        return Intrinsics.areEqual(this.title, section.title) && Intrinsics.areEqual(this.value, section.value);
    }

    public int hashCode() {
        return (this.title.hashCode() * 31) + this.value.hashCode();
    }

    public String toString() {
        return "Section(title=" + this.title + ", value=" + this.value + ')';
    }

    public Section(Text text, Text text2) {
        Intrinsics.checkNotNullParameter(text, "title");
        Intrinsics.checkNotNullParameter(text2, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        this.title = text;
        this.value = text2;
    }

    public final Text getTitle() {
        return this.title;
    }

    public final Text getValue() {
        return this.value;
    }
}
