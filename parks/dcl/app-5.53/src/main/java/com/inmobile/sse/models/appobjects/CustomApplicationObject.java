package com.inmobile.sse.models.appobjects;

import com.google.gson.annotations.SerializedName;
import com.inmobile.sse.models.IApplicationObject;
import com.inmobile.sse.models.appobjectdata.CustomLogAppObjData;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.twilio.voice.EventKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u0002\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/inmobile/sse/models/appobjects/CustomApplicationObject;", "Lcom/inmobile/sse/models/IApplicationObject;", AnalyticsAttribute.TYPE_ATTRIBUTE, "", EventKeys.DATA, "Lcom/inmobile/sse/models/appobjectdata/CustomLogAppObjData;", "(Ljava/lang/String;Lcom/inmobile/sse/models/appobjectdata/CustomLogAppObjData;)V", "getData", "()Lcom/inmobile/sse/models/appobjectdata/CustomLogAppObjData;", "setData", "(Lcom/inmobile/sse/models/appobjectdata/CustomLogAppObjData;)V", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class CustomApplicationObject implements IApplicationObject {

    /* JADX INFO: renamed from: ё0451045104510451ёё, reason: contains not printable characters */
    public static int f8950451045104510451 = 16;

    /* JADX INFO: renamed from: ё0451ёёё0451ё, reason: contains not printable characters */
    public static int f89604510451 = 2;

    /* JADX INFO: renamed from: ёёё0451ё0451ё, reason: contains not printable characters */
    public static int f89704510451 = 0;

    /* JADX INFO: renamed from: ёёёёё0451ё, reason: contains not printable characters */
    public static int f8980451 = 1;

    @SerializedName(EventKeys.DATA)
    private CustomLogAppObjData data;

    @SerializedName(AnalyticsAttribute.TYPE_ATTRIBUTE)
    private String type;

    public CustomApplicationObject(String str, CustomLogAppObjData customLogAppObjData) {
        Intrinsics.checkNotNullParameter(str, AnalyticsAttribute.TYPE_ATTRIBUTE);
        this.type = str;
        this.data = customLogAppObjData;
    }

    public /* synthetic */ CustomApplicationObject(String str, CustomLogAppObjData customLogAppObjData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : customLogAppObjData);
    }

    public static /* synthetic */ CustomApplicationObject copy$default(CustomApplicationObject customApplicationObject, String str, CustomLogAppObjData customLogAppObjData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = customApplicationObject.getType();
        }
        int i2 = f8950451045104510451;
        if (((f8980451 + i2) * i2) % f89604510451 != f89704510451) {
            f8950451045104510451 = m99504510451();
            f89704510451 = m99504510451();
        }
        if ((i & 2) != 0) {
            customLogAppObjData = customApplicationObject.data;
            int i3 = f8950451045104510451;
            if ((i3 * (f8980451 + i3)) % f89604510451 != 0) {
                f8950451045104510451 = 67;
                f89704510451 = m99504510451();
            }
        }
        return customApplicationObject.copy(str, customLogAppObjData);
    }

    /* JADX INFO: renamed from: ё04510451ёё0451ё, reason: contains not printable characters */
    public static int m992045104510451() {
        return 1;
    }

    /* JADX INFO: renamed from: ё0451ё0451ё0451ё, reason: contains not printable characters */
    public static int m993045104510451() {
        return 2;
    }

    /* JADX INFO: renamed from: ёё04510451ё0451ё, reason: contains not printable characters */
    public static int m994045104510451() {
        return 0;
    }

    /* JADX INFO: renamed from: ёё0451ёё0451ё, reason: contains not printable characters */
    public static int m99504510451() {
        return 80;
    }

    public final String component1() {
        int i = f8950451045104510451;
        if ((i * (f8980451 + i)) % f89604510451 != 0) {
            f8950451045104510451 = 42;
            f89704510451 = 49;
            if (((m99504510451() + f8980451) * m99504510451()) % f89604510451 != f89704510451) {
                f8950451045104510451 = 95;
                f89704510451 = 74;
            }
        }
        return getType();
    }

    public final CustomLogAppObjData component2() {
        CustomLogAppObjData customLogAppObjData = this.data;
        int i = f8950451045104510451;
        int i2 = f8980451;
        int i3 = i + i2;
        if ((i * (i2 + i)) % m993045104510451() != 0) {
            f8950451045104510451 = m99504510451();
            f89704510451 = 14;
        }
        if ((i3 * f8950451045104510451) % f89604510451 != f89704510451) {
            f8950451045104510451 = m99504510451();
            f89704510451 = 33;
        }
        return customLogAppObjData;
    }

    public final CustomApplicationObject copy(String type, CustomLogAppObjData data) {
        Intrinsics.checkNotNullParameter(type, AnalyticsAttribute.TYPE_ATTRIBUTE);
        int i = f8950451045104510451;
        int i2 = f8980451;
        int i3 = i * (i + i2);
        int i4 = f89604510451;
        if (i3 % i4 != 0) {
            f8950451045104510451 = 92;
            f89704510451 = 18;
            if (((i2 + 92) * 92) % i4 != 18) {
                f8950451045104510451 = m99504510451();
                f89704510451 = m99504510451();
            }
        }
        return new CustomApplicationObject(type, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomApplicationObject)) {
            return false;
        }
        CustomApplicationObject customApplicationObject = (CustomApplicationObject) other;
        int iM99504510451 = (m99504510451() + f8980451) * m99504510451();
        int i = f89604510451;
        int i2 = iM99504510451 % i;
        int i3 = f89704510451;
        if (i2 != i3) {
            int i4 = f8950451045104510451;
            if (((f8980451 + i4) * i4) % i != i3) {
                f8950451045104510451 = 64;
                f89704510451 = m99504510451();
            }
            f8950451045104510451 = m99504510451();
            f89704510451 = 31;
        }
        return Intrinsics.areEqual(getType(), customApplicationObject.getType()) && Intrinsics.areEqual(this.data, customApplicationObject.data);
    }

    public final CustomLogAppObjData getData() {
        int i = f8950451045104510451;
        if ((i * (f8980451 + i)) % f89604510451 != 0) {
            int iM99504510451 = m99504510451();
            int i2 = f8950451045104510451;
            if ((i2 * (f8980451 + i2)) % f89604510451 != 0) {
                f8950451045104510451 = m99504510451();
                f8980451 = 78;
            }
            f8950451045104510451 = iM99504510451;
            f8980451 = m99504510451();
        }
        return this.data;
    }

    @Override // com.inmobile.sse.models.IApplicationObject
    public String getType() {
        String str = this.type;
        int i = f8950451045104510451;
        int i2 = f8980451;
        int i3 = (i + i2) * i;
        int i4 = f89604510451;
        if ((i * (i2 + i)) % i4 != 0) {
            f8950451045104510451 = 22;
            f8980451 = m99504510451();
        }
        if (i3 % i4 != 0) {
            f8950451045104510451 = m99504510451();
            f8980451 = 9;
        }
        return str;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2 = getType().hashCode();
        int i = f8950451045104510451;
        if ((i * (f8980451 + i)) % m993045104510451() != 0) {
            f8950451045104510451 = m99504510451();
            f89704510451 = m99504510451();
        }
        int i2 = iHashCode2 * 31;
        CustomLogAppObjData customLogAppObjData = this.data;
        if (customLogAppObjData == null) {
            int i3 = f8950451045104510451;
            if (((f8980451 + i3) * i3) % f89604510451 != f89704510451) {
                f8950451045104510451 = 71;
                f89704510451 = m99504510451();
            }
            iHashCode = 0;
        } else {
            iHashCode = customLogAppObjData.hashCode();
        }
        return i2 + iHashCode;
    }

    public final void setData(CustomLogAppObjData customLogAppObjData) {
        this.data = customLogAppObjData;
    }

    @Override // com.inmobile.sse.models.IApplicationObject
    public void setType(String str) {
        int i = f8950451045104510451;
        if ((i * (m992045104510451() + i)) % f89604510451 != 0) {
            int iM99504510451 = m99504510451();
            int i2 = f8950451045104510451;
            if ((i2 * (m992045104510451() + i2)) % f89604510451 != 0) {
                f8950451045104510451 = m99504510451();
                f8980451 = 58;
            }
            f8950451045104510451 = iM99504510451;
            f8980451 = 11;
        }
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.type = str;
    }

    public String toString() {
        int i = f8950451045104510451;
        if (((f8980451 + i) * i) % f89604510451 != m994045104510451()) {
            f8950451045104510451 = m99504510451();
            f89704510451 = 78;
        }
        String type = getType();
        int i2 = f8950451045104510451;
        if (((f8980451 + i2) * i2) % f89604510451 != f89704510451) {
            f8950451045104510451 = 33;
            f89704510451 = m99504510451();
        }
        return "CustomApplicationObject(type=" + type + ", data=" + this.data + ")";
    }
}
