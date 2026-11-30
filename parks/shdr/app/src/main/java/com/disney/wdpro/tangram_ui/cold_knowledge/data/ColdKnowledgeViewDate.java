package com.disney.wdpro.tangram_ui.cold_knowledge.data;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\tHÆ\u0003JP\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0014\b\u0002\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\tHÆ\u0001¢\u0006\u0002\u0010#J\u0013\u0010$\u001a\u00020\u001a2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u0005HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0015\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000eR\u001d\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u001a8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006("}, d2 = {"Lcom/disney/wdpro/tangram_ui/cold_knowledge/data/ColdKnowledgeViewDate;", "", "question", "", "answerIndex", "", "selectedIndex", "uri", "optionList", "", "Lcom/disney/wdpro/tangram_ui/cold_knowledge/data/CardData;", "<init>", "(Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/String;Ljava/util/List;)V", "getQuestion", "()Ljava/lang/String;", "getAnswerIndex", "()I", "getSelectedIndex", "()Ljava/lang/Integer;", "setSelectedIndex", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getUri", "getOptionList", "()Ljava/util/List;", "result", "", "getResult", "()Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", UIProperty.action_type_copy, "(Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/String;Ljava/util/List;)Lcom/disney/wdpro/tangram_ui/cold_knowledge/data/ColdKnowledgeViewDate;", "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "toString", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ColdKnowledgeViewDate {
    private final int answerIndex;
    private final List<List<CardData>> optionList;
    private final String question;
    private Integer selectedIndex;
    private final String uri;

    /* JADX WARN: Multi-variable type inference failed */
    public ColdKnowledgeViewDate(String question, int i, Integer num, String str, List<? extends List<CardData>> optionList) {
        Intrinsics.checkNotNullParameter(question, "question");
        Intrinsics.checkNotNullParameter(optionList, "optionList");
        this.question = question;
        this.answerIndex = i;
        this.selectedIndex = num;
        this.uri = str;
        this.optionList = optionList;
    }

    public /* synthetic */ ColdKnowledgeViewDate(String str, int i, Integer num, String str2, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? null : num, (i2 & 8) != 0 ? null : str2, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ColdKnowledgeViewDate copy$default(ColdKnowledgeViewDate coldKnowledgeViewDate, String str, int i, Integer num, String str2, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = coldKnowledgeViewDate.question;
        }
        if ((i2 & 2) != 0) {
            i = coldKnowledgeViewDate.answerIndex;
        }
        if ((i2 & 4) != 0) {
            num = coldKnowledgeViewDate.selectedIndex;
        }
        if ((i2 & 8) != 0) {
            str2 = coldKnowledgeViewDate.uri;
        }
        if ((i2 & 16) != 0) {
            list = coldKnowledgeViewDate.optionList;
        }
        List list2 = list;
        Integer num2 = num;
        return coldKnowledgeViewDate.copy(str, i, num2, str2, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getQuestion() {
        return this.question;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getAnswerIndex() {
        return this.answerIndex;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getSelectedIndex() {
        return this.selectedIndex;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUri() {
        return this.uri;
    }

    public final List<List<CardData>> component5() {
        return this.optionList;
    }

    public final ColdKnowledgeViewDate copy(String question, int answerIndex, Integer selectedIndex, String uri, List<? extends List<CardData>> optionList) {
        Intrinsics.checkNotNullParameter(question, "question");
        Intrinsics.checkNotNullParameter(optionList, "optionList");
        return new ColdKnowledgeViewDate(question, answerIndex, selectedIndex, uri, optionList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ColdKnowledgeViewDate)) {
            return false;
        }
        ColdKnowledgeViewDate coldKnowledgeViewDate = (ColdKnowledgeViewDate) other;
        return Intrinsics.areEqual(this.question, coldKnowledgeViewDate.question) && this.answerIndex == coldKnowledgeViewDate.answerIndex && Intrinsics.areEqual(this.selectedIndex, coldKnowledgeViewDate.selectedIndex) && Intrinsics.areEqual(this.uri, coldKnowledgeViewDate.uri) && Intrinsics.areEqual(this.optionList, coldKnowledgeViewDate.optionList);
    }

    public final int getAnswerIndex() {
        return this.answerIndex;
    }

    public final List<List<CardData>> getOptionList() {
        return this.optionList;
    }

    public final String getQuestion() {
        return this.question;
    }

    public final Boolean getResult() {
        Integer num = this.selectedIndex;
        if (num != null) {
            return Boolean.valueOf(num != null && this.answerIndex == num.intValue());
        }
        return null;
    }

    public final Integer getSelectedIndex() {
        return this.selectedIndex;
    }

    public final String getUri() {
        return this.uri;
    }

    public int hashCode() {
        int iHashCode = ((this.question.hashCode() * 31) + Integer.hashCode(this.answerIndex)) * 31;
        Integer num = this.selectedIndex;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.uri;
        return ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + this.optionList.hashCode();
    }

    public final void setSelectedIndex(Integer num) {
        this.selectedIndex = num;
    }

    public String toString() {
        return "ColdKnowledgeViewDate(question=" + this.question + ", answerIndex=" + this.answerIndex + ", selectedIndex=" + this.selectedIndex + ", uri=" + this.uri + ", optionList=" + this.optionList + ")";
    }
}
