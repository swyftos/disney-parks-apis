package jp.tokyodisneyresort.portalapp.ui.experienceshare.group;

import O1.f;
import android.os.Bundle;
import android.os.Parcelable;
import java.io.Serializable;
import java.util.Date;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.experienceshare.group.a, reason: from toString */
/* JADX INFO: compiled from: ExperienceShareGroupMemberListFragmentArgs.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0013B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u001a"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/experienceshare/group/a;", "LO1/f;", "Ljava/util/Date;", "keySelectedDate", "Ljava/io/Serializable;", "keyTransitionType", "<init>", "(Ljava/util/Date;Ljava/io/Serializable;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Date;", "()Ljava/util/Date;", "b", "Ljava/io/Serializable;", "()Ljava/io/Serializable;", "c", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final /* data */ class ExperienceShareGroupMemberListFragmentArgs implements f {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final Date keySelectedDate;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final Serializable keyTransitionType;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.experienceshare.group.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: ExperienceShareGroupMemberListFragmentArgs.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/experienceshare/group/a$a;", "", "<init>", "()V", "Landroid/os/Bundle;", "bundle", "Ljp/tokyodisneyresort/portalapp/ui/experienceshare/group/a;", "a", "(Landroid/os/Bundle;)Ljp/tokyodisneyresort/portalapp/ui/experienceshare/group/a;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final ExperienceShareGroupMemberListFragmentArgs a(Bundle bundle) {
            C1346t.f(bundle, "bundle");
            bundle.setClassLoader(ExperienceShareGroupMemberListFragmentArgs.class.getClassLoader());
            if (!bundle.containsKey("key_selected_date")) {
                throw new IllegalArgumentException("Required argument \"key_selected_date\" is missing and does not have an android:defaultValue");
            }
            if (!Parcelable.class.isAssignableFrom(Date.class) && !Serializable.class.isAssignableFrom(Date.class)) {
                throw new UnsupportedOperationException(Date.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
            Date date = (Date) bundle.get("key_selected_date");
            if (date == null) {
                throw new IllegalArgumentException("Argument \"key_selected_date\" is marked as non-null but was passed a null value.");
            }
            if (!bundle.containsKey("key_transition_type")) {
                throw new IllegalArgumentException("Required argument \"key_transition_type\" is missing and does not have an android:defaultValue");
            }
            if (Parcelable.class.isAssignableFrom(Serializable.class) || Serializable.class.isAssignableFrom(Serializable.class)) {
                Serializable serializable = (Serializable) bundle.get("key_transition_type");
                if (serializable != null) {
                    return new ExperienceShareGroupMemberListFragmentArgs(date, serializable);
                }
                throw new IllegalArgumentException("Argument \"key_transition_type\" is marked as non-null but was passed a null value.");
            }
            throw new UnsupportedOperationException(Serializable.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
        }

        private Companion() {
        }
    }

    public ExperienceShareGroupMemberListFragmentArgs(Date keySelectedDate, Serializable keyTransitionType) {
        C1346t.f(keySelectedDate, "keySelectedDate");
        C1346t.f(keyTransitionType, "keyTransitionType");
        this.keySelectedDate = keySelectedDate;
        this.keyTransitionType = keyTransitionType;
    }

    public static final ExperienceShareGroupMemberListFragmentArgs fromBundle(Bundle bundle) {
        return INSTANCE.a(bundle);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Date getKeySelectedDate() {
        return this.keySelectedDate;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Serializable getKeyTransitionType() {
        return this.keyTransitionType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExperienceShareGroupMemberListFragmentArgs)) {
            return false;
        }
        ExperienceShareGroupMemberListFragmentArgs experienceShareGroupMemberListFragmentArgs = (ExperienceShareGroupMemberListFragmentArgs) other;
        return C1346t.a(this.keySelectedDate, experienceShareGroupMemberListFragmentArgs.keySelectedDate) && C1346t.a(this.keyTransitionType, experienceShareGroupMemberListFragmentArgs.keyTransitionType);
    }

    public int hashCode() {
        return (this.keySelectedDate.hashCode() * 31) + this.keyTransitionType.hashCode();
    }

    public String toString() {
        return "ExperienceShareGroupMemberListFragmentArgs(keySelectedDate=" + this.keySelectedDate + ", keyTransitionType=" + this.keyTransitionType + ")";
    }
}
