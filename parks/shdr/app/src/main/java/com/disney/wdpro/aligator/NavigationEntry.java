package com.disney.wdpro.aligator;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.Preconditions;
import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public abstract class NavigationEntry implements Parcelable {
    private final CustomAnimations animations;
    private final boolean home;
    private final Boolean loginRequired;
    private final boolean sticky;
    private final Object target;
    private final String title;

    public static abstract class Builder {
        private CustomAnimations animations;
        private boolean home;
        private Boolean loginRequired;
        protected Navigator navigator;
        private boolean sticky;
        protected Object target;
        private String title;

        Builder(NavigationEntry navigationEntry) {
            this.title = null;
            this.home = false;
            this.sticky = false;
            this.target = navigationEntry.target;
            this.animations = navigationEntry.animations;
            this.title = navigationEntry.title;
            this.home = navigationEntry.home;
            this.loginRequired = navigationEntry.loginRequired;
            this.sticky = navigationEntry.sticky;
        }

        Builder(Navigator navigator, Object obj) {
            this.title = null;
            this.home = false;
            this.sticky = false;
            this.target = Preconditions.checkNotNull(obj);
            this.navigator = navigator;
        }

        protected abstract NavigationEntry build();

        public void navigate() {
            Preconditions.checkNotNull(this.navigator, "The navigator instance is null when trying to execute a navigation entry. This could happen if the Builder was created manually outside the Navigator context.");
            this.navigator.navigateTo(build());
        }

        protected abstract Builder self();

        public Builder withAnimations(CustomAnimations customAnimations) {
            this.animations = customAnimations;
            return self();
        }

        public Builder withLoginCheck() {
            this.loginRequired = Boolean.TRUE;
            return self();
        }
    }

    public static class CustomAnimations implements Serializable {
        private static final long serialVersionUID = 1;
        public final int enter;
        public final int exit;
        public final int popEnter;
        public final int popExit;

        public CustomAnimations(int i, int i2) {
            this(i, i2, 0, 0);
        }

        public CustomAnimations(int i, int i2, int i3, int i4) {
            this.enter = i;
            this.exit = i2;
            this.popEnter = i3;
            this.popExit = i4;
        }
    }

    protected NavigationEntry(Parcel parcel, Object obj) {
        this.home = ((Boolean) parcel.readValue(null)).booleanValue();
        this.title = (String) parcel.readValue(null);
        this.animations = (CustomAnimations) parcel.readValue(null);
        this.loginRequired = (Boolean) parcel.readValue(null);
        this.sticky = ((Boolean) parcel.readValue(null)).booleanValue();
        this.target = obj;
    }

    protected NavigationEntry(Builder builder) {
        this.target = builder.target;
        this.animations = builder.animations;
        this.title = builder.title;
        this.home = builder.home;
        this.loginRequired = builder.loginRequired;
        this.sticky = builder.sticky;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CustomAnimations getAnimations() {
        return this.animations;
    }

    public abstract Class getInternalTargetClass();

    public Object getTarget() {
        return this.target;
    }

    public boolean isLoginRequired() {
        Boolean boolValueOf;
        Boolean bool = this.loginRequired;
        if (bool == null) {
            try {
                Class internalTargetClass = getInternalTargetClass();
                if (internalTargetClass != null) {
                    boolValueOf = Boolean.valueOf(internalTargetClass.getAnnotation(AuthenticationRequired.class) != null);
                } else {
                    boolValueOf = Boolean.FALSE;
                }
                bool = boolValueOf;
            } catch (ClassNotFoundException unused) {
                bool = Boolean.FALSE;
            }
        }
        return bool.booleanValue();
    }

    public boolean isSticky() {
        return this.sticky;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeValue(Boolean.valueOf(this.home));
        parcel.writeValue(this.title);
        parcel.writeValue(this.animations);
        parcel.writeValue(this.loginRequired);
        parcel.writeValue(Boolean.valueOf(this.sticky));
    }
}
