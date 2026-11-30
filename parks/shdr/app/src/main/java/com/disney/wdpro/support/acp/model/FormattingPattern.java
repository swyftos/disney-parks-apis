package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0006HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/support/acp/model/FormattingPattern;", "Ljava/io/Serializable;", "pattern", "", "Lcom/disney/wdpro/support/acp/model/PatternValue;", "wildcard", "", "separator", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getPattern", "()Ljava/util/List;", "getWildcard", "()Ljava/lang/String;", "getSeparator", "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FormattingPattern implements Serializable {
    private final List<PatternValue> pattern;
    private final String separator;
    private final String wildcard;

    public FormattingPattern() {
        this(null, null, null, 7, null);
    }

    public FormattingPattern(List<PatternValue> list, String str, String str2) {
        this.pattern = list;
        this.wildcard = str;
        this.separator = str2;
    }

    public /* synthetic */ FormattingPattern(List list, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FormattingPattern copy$default(FormattingPattern formattingPattern, List list, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = formattingPattern.pattern;
        }
        if ((i & 2) != 0) {
            str = formattingPattern.wildcard;
        }
        if ((i & 4) != 0) {
            str2 = formattingPattern.separator;
        }
        return formattingPattern.copy(list, str, str2);
    }

    public final List<PatternValue> component1() {
        return this.pattern;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getWildcard() {
        return this.wildcard;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSeparator() {
        return this.separator;
    }

    public final FormattingPattern copy(List<PatternValue> pattern, String wildcard, String separator) {
        return new FormattingPattern(pattern, wildcard, separator);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FormattingPattern)) {
            return false;
        }
        FormattingPattern formattingPattern = (FormattingPattern) other;
        return Intrinsics.areEqual(this.pattern, formattingPattern.pattern) && Intrinsics.areEqual(this.wildcard, formattingPattern.wildcard) && Intrinsics.areEqual(this.separator, formattingPattern.separator);
    }

    public final List<PatternValue> getPattern() {
        return this.pattern;
    }

    public final String getSeparator() {
        return this.separator;
    }

    public final String getWildcard() {
        return this.wildcard;
    }

    public int hashCode() {
        List<PatternValue> list = this.pattern;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.wildcard;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.separator;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "FormattingPattern(pattern=" + this.pattern + ", wildcard=" + this.wildcard + ", separator=" + this.separator + ")";
    }
}
