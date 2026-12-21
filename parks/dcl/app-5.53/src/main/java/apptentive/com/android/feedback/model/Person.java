package apptentive.com.android.feedback.model;

import apptentive.com.android.feedback.model.payloads.PersonPayload;
import apptentive.com.android.feedback.utils.SensitiveDataUtils;
import apptentive.com.android.serialization.json.JsonConverter;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Person.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003JC\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\r\u0010\u001c\u001a\u00020\u001dH\u0000¢\u0006\u0002\b\u001eJ\b\u0010\u001f\u001a\u00020\u0003H\u0016R\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\r¨\u0006 "}, d2 = {"Lapptentive/com/android/feedback/model/Person;", "", "id", "", "email", "name", "mParticleId", "customData", "Lapptentive/com/android/feedback/model/CustomData;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lapptentive/com/android/feedback/model/CustomData;)V", "getCustomData", "()Lapptentive/com/android/feedback/model/CustomData;", "getEmail", "()Ljava/lang/String;", "getId", "getMParticleId", "getName", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toPersonPayload", "Lapptentive/com/android/feedback/model/payloads/PersonPayload;", "toPersonPayload$apptentive_feedback_release", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class Person {

    @SensitiveDataKey
    private final CustomData customData;
    private final String email;
    private final String id;

    @SensitiveDataKey
    private final String mParticleId;
    private final String name;

    public Person() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ Person copy$default(Person person, String str, String str2, String str3, String str4, CustomData customData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = person.id;
        }
        if ((i & 2) != 0) {
            str2 = person.email;
        }
        if ((i & 4) != 0) {
            str3 = person.name;
        }
        if ((i & 8) != 0) {
            str4 = person.mParticleId;
        }
        if ((i & 16) != 0) {
            customData = person.customData;
        }
        CustomData customData2 = customData;
        String str5 = str3;
        return person.copy(str, str2, str5, str4, customData2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMParticleId() {
        return this.mParticleId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CustomData getCustomData() {
        return this.customData;
    }

    public final Person copy(String id, String email, String name, String mParticleId, CustomData customData) {
        Intrinsics.checkNotNullParameter(customData, "customData");
        return new Person(id, email, name, mParticleId, customData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Person)) {
            return false;
        }
        Person person = (Person) other;
        return Intrinsics.areEqual(this.id, person.id) && Intrinsics.areEqual(this.email, person.email) && Intrinsics.areEqual(this.name, person.name) && Intrinsics.areEqual(this.mParticleId, person.mParticleId) && Intrinsics.areEqual(this.customData, person.customData);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.email;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.name;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.mParticleId;
        return ((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.customData.hashCode();
    }

    public Person(String str, String str2, String str3, String str4, CustomData customData) {
        Intrinsics.checkNotNullParameter(customData, "customData");
        this.id = str;
        this.email = str2;
        this.name = str3;
        this.mParticleId = str4;
        this.customData = customData;
    }

    public final String getId() {
        return this.id;
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getName() {
        return this.name;
    }

    public final String getMParticleId() {
        return this.mParticleId;
    }

    public /* synthetic */ Person(String str, String str2, String str3, String str4, CustomData customData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? new CustomData(null, 1, null) : customData);
    }

    public final CustomData getCustomData() {
        return this.customData;
    }

    public String toString() {
        return SensitiveDataUtils.INSTANCE.logWithSanitizeCheck$apptentive_feedback_release(Person.class, JsonConverter.INSTANCE.toJsonObject(this));
    }

    public final PersonPayload toPersonPayload$apptentive_feedback_release() {
        return new PersonPayload(null, this.id, this.email, this.name, this.mParticleId, this.customData.getContent(), 1, null);
    }
}
