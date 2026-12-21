package com.inmobile.sse.models.appobjects;

import com.google.gson.annotations.SerializedName;
import com.inmobile.sse.models.IAppObjectData;
import com.inmobile.sse.models.IApplicationObject;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.twilio.voice.EventKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u0002\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/inmobile/sse/models/appobjects/ApplicationObject;", "Lcom/inmobile/sse/models/IApplicationObject;", AnalyticsAttribute.TYPE_ATTRIBUTE, "", EventKeys.DATA, "Lcom/inmobile/sse/models/IAppObjectData;", "(Ljava/lang/String;Lcom/inmobile/sse/models/IAppObjectData;)V", "getData", "()Lcom/inmobile/sse/models/IAppObjectData;", "setData", "(Lcom/inmobile/sse/models/IAppObjectData;)V", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class ApplicationObject implements IApplicationObject {

    /* JADX INFO: renamed from: ё04510451ё0451ёё, reason: contains not printable characters */
    public static int f891045104510451 = 2;

    /* JADX INFO: renamed from: ё0451ёё0451ёё, reason: contains not printable characters */
    public static int f89204510451 = 0;

    /* JADX INFO: renamed from: ёё0451ё0451ёё, reason: contains not printable characters */
    public static int f89304510451 = 1;

    /* JADX INFO: renamed from: ёёёё0451ёё, reason: contains not printable characters */
    public static int f8940451 = 33;

    @SerializedName(EventKeys.DATA)
    private IAppObjectData data;

    @SerializedName(AnalyticsAttribute.TYPE_ATTRIBUTE)
    private String type;

    public ApplicationObject(String str, IAppObjectData iAppObjectData) {
        Intrinsics.checkNotNullParameter(str, AnalyticsAttribute.TYPE_ATTRIBUTE);
        this.type = str;
        this.data = iAppObjectData;
    }

    public /* synthetic */ ApplicationObject(String str, IAppObjectData iAppObjectData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : iAppObjectData);
    }

    public static /* synthetic */ ApplicationObject copy$default(ApplicationObject applicationObject, String str, IAppObjectData iAppObjectData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = applicationObject.getType();
        }
        if ((i & 2) != 0) {
            iAppObjectData = applicationObject.data;
        }
        int i2 = f8940451;
        if (((f89304510451 + i2) * i2) % m989045104510451() != f89204510451) {
            f8940451 = 39;
            f89204510451 = 97;
        }
        int i3 = f8940451;
        if ((i3 * (f89304510451 + i3)) % m989045104510451() != 0) {
            f8940451 = m99104510451();
            f89204510451 = 5;
        }
        return applicationObject.copy(str, iAppObjectData);
    }

    /* JADX INFO: renamed from: ё0451ё04510451ёё, reason: contains not printable characters */
    public static int m989045104510451() {
        return 2;
    }

    /* JADX INFO: renamed from: ёё045104510451ёё, reason: contains not printable characters */
    public static int m990045104510451() {
        return 1;
    }

    /* JADX INFO: renamed from: ёёё04510451ёё, reason: contains not printable characters */
    public static int m99104510451() {
        return 40;
    }

    public final String component1() {
        int iM99104510451 = m99104510451();
        if ((iM99104510451 * (f89304510451 + iM99104510451)) % f891045104510451 != 0) {
            f8940451 = m99104510451();
            f89204510451 = 57;
        }
        String type = getType();
        int i = f8940451;
        if ((i * (f89304510451 + i)) % f891045104510451 != 0) {
            f8940451 = m99104510451();
            f89204510451 = m99104510451();
        }
        return type;
    }

    public final IAppObjectData component2() {
        int i = f8940451;
        if ((i * (f89304510451 + i)) % f891045104510451 != 0) {
            f8940451 = 74;
            f89204510451 = 38;
        }
        return this.data;
    }

    public final ApplicationObject copy(String type, IAppObjectData data) {
        Intrinsics.checkNotNullParameter(type, AnalyticsAttribute.TYPE_ATTRIBUTE);
        return new ApplicationObject(type, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApplicationObject)) {
            return false;
        }
        ApplicationObject applicationObject = (ApplicationObject) other;
        int i = f8940451;
        if (((f89304510451 + i) * i) % f891045104510451 != f89204510451) {
            f8940451 = 97;
            f89204510451 = m99104510451();
        }
        String type = getType();
        if (((f8940451 + m990045104510451()) * f8940451) % f891045104510451 != f89204510451) {
            f8940451 = 26;
            f89204510451 = 81;
        }
        return Intrinsics.areEqual(type, applicationObject.getType()) && Intrinsics.areEqual(this.data, applicationObject.data);
    }

    public final IAppObjectData getData() {
        int i = f8940451;
        if ((i * (f89304510451 + i)) % f891045104510451 != 0) {
            f8940451 = 8;
            f89204510451 = m99104510451();
        }
        return this.data;
    }

    @Override // com.inmobile.sse.models.IApplicationObject
    public String getType() {
        int i = f8940451;
        int i2 = f89304510451;
        if (((i + i2) * i) % f891045104510451 != f89204510451) {
            if (((i2 + i) * i) % m989045104510451() != f89204510451) {
                f8940451 = 27;
                f89204510451 = 63;
            }
            f8940451 = m99104510451();
            f89204510451 = m99104510451();
        }
        return this.type;
    }

    public int hashCode() {
        int iHashCode;
        int i = f8940451;
        if (((f89304510451 + i) * i) % f891045104510451 != f89204510451) {
            f8940451 = m99104510451();
            f89204510451 = m99104510451();
        }
        int iHashCode2 = getType().hashCode() * 31;
        IAppObjectData iAppObjectData = this.data;
        if (iAppObjectData == null) {
            iHashCode = 0;
        } else {
            iHashCode = iAppObjectData.hashCode();
            int i2 = f8940451;
            if ((i2 * (f89304510451 + i2)) % f891045104510451 != 0) {
                f8940451 = 65;
                f89204510451 = m99104510451();
            }
        }
        return iHashCode2 + iHashCode;
    }

    public final void setData(IAppObjectData iAppObjectData) {
        int i = f8940451;
        if ((i * (f89304510451 + i)) % f891045104510451 != 0) {
            f8940451 = m99104510451();
            f89204510451 = m99104510451();
            int i2 = f8940451;
            if ((i2 * (f89304510451 + i2)) % f891045104510451 != 0) {
                f8940451 = m99104510451();
                f89204510451 = m99104510451();
            }
        }
        this.data = iAppObjectData;
    }

    @Override // com.inmobile.sse.models.IApplicationObject
    public void setType(String str) {
        int i = f8940451;
        if (((f89304510451 + i) * i) % f891045104510451 != f89204510451) {
            f8940451 = m99104510451();
            f89204510451 = m99104510451();
        }
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        int i2 = f8940451;
        if (((f89304510451 + i2) * i2) % m989045104510451() != f89204510451) {
            f8940451 = 22;
            f89204510451 = m99104510451();
        }
        this.type = str;
    }

    public String toString() {
        String type = getType();
        int i = f8940451;
        if ((i * (m990045104510451() + i)) % f891045104510451 != 0) {
            f8940451 = m99104510451();
            f89204510451 = 0;
        }
        return "ApplicationObject(type=" + type + ", data=" + this.data + ")";
    }
}
