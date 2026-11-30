package com.disney.wdpro.support.models;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0018B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005R\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/support/models/FormatData;", "", "formatedContent", "", "<init>", "(Ljava/lang/String;)V", "getFormatedContent", "()Ljava/lang/String;", "setFormatedContent", "positionDatas", "", "Lcom/disney/wdpro/support/models/FormatData$PositionData;", "getPositionDatas", "()Ljava/util/List;", "setPositionDatas", "(Ljava/util/List;)V", "component1", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "PositionData", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FormatData {
    private String formatedContent;
    private List<PositionData> positionDatas;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\u0018\u00002\u00020\u0001B+\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nB5\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\rR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b\u001d\u0010\u0017R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0015\"\u0004\b\u001f\u0010\u0017¨\u0006 "}, d2 = {"Lcom/disney/wdpro/support/models/FormatData$PositionData;", "", "start", "", "end", "url", "", "type", "Lcom/disney/wdpro/support/models/LinkType;", "<init>", "(IILjava/lang/String;Lcom/disney/wdpro/support/models/LinkType;)V", "selfAim", "selfContent", "(IILjava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/models/LinkType;)V", "getStart", "()I", "setStart", "(I)V", "getEnd", "setEnd", "getUrl", "()Ljava/lang/String;", "setUrl", "(Ljava/lang/String;)V", "getType", "()Lcom/disney/wdpro/support/models/LinkType;", "setType", "(Lcom/disney/wdpro/support/models/LinkType;)V", "getSelfAim", "setSelfAim", "getSelfContent", "setSelfContent", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class PositionData {
        private int end;
        private String selfAim;
        private String selfContent;
        private int start;
        private LinkType type;
        private String url;

        public PositionData(int i, int i2, String str, LinkType type) {
            Intrinsics.checkNotNullParameter(type, "type");
            this.start = i;
            this.end = i2;
            this.url = str;
            this.type = type;
        }

        public PositionData(int i, int i2, String str, String str2, LinkType type) {
            Intrinsics.checkNotNullParameter(type, "type");
            this.start = i;
            this.end = i2;
            this.selfAim = str;
            this.selfContent = str2;
            this.type = type;
        }

        public final int getEnd() {
            return this.end;
        }

        public final String getSelfAim() {
            return this.selfAim;
        }

        public final String getSelfContent() {
            return this.selfContent;
        }

        public final int getStart() {
            return this.start;
        }

        public final LinkType getType() {
            return this.type;
        }

        public final String getUrl() {
            return this.url;
        }

        public final void setEnd(int i) {
            this.end = i;
        }

        public final void setSelfAim(String str) {
            this.selfAim = str;
        }

        public final void setSelfContent(String str) {
            this.selfContent = str;
        }

        public final void setStart(int i) {
            this.start = i;
        }

        public final void setType(LinkType linkType) {
            Intrinsics.checkNotNullParameter(linkType, "<set-?>");
            this.type = linkType;
        }

        public final void setUrl(String str) {
            this.url = str;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FormatData() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public FormatData(String str) {
        this.formatedContent = str;
    }

    public /* synthetic */ FormatData(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str);
    }

    public static /* synthetic */ FormatData copy$default(FormatData formatData, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = formatData.formatedContent;
        }
        return formatData.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFormatedContent() {
        return this.formatedContent;
    }

    public final FormatData copy(String formatedContent) {
        return new FormatData(formatedContent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof FormatData) && Intrinsics.areEqual(this.formatedContent, ((FormatData) other).formatedContent);
    }

    public final String getFormatedContent() {
        return this.formatedContent;
    }

    public final List<PositionData> getPositionDatas() {
        return this.positionDatas;
    }

    public int hashCode() {
        String str = this.formatedContent;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final void setFormatedContent(String str) {
        this.formatedContent = str;
    }

    public final void setPositionDatas(List<PositionData> list) {
        this.positionDatas = list;
    }

    public String toString() {
        return "FormatData(formatedContent=" + this.formatedContent + ")";
    }
}
