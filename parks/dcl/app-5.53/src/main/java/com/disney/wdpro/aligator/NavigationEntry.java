package com.disney.wdpro.aligator;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.dlog.DLog;
import com.google.common.base.Preconditions;
import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public abstract class NavigationEntry<T> implements Parcelable {
    private final CustomAnimations animations;
    private final boolean home;
    private final Boolean loginRequired;
    private final boolean sticky;
    private final T target;
    private final String title;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public abstract Class<?> getInternalTargetClass() throws ClassNotFoundException;

    protected NavigationEntry(Builder<?, T> builder) {
        this.target = builder.target;
        this.animations = ((Builder) builder).animations;
        this.title = ((Builder) builder).title;
        this.home = ((Builder) builder).home;
        this.loginRequired = ((Builder) builder).loginRequired;
        this.sticky = ((Builder) builder).sticky;
    }

    protected NavigationEntry(Parcel parcel, T t) {
        this.home = ((Boolean) parcel.readValue(null)).booleanValue();
        this.title = (String) parcel.readValue(null);
        this.animations = (CustomAnimations) parcel.readValue(null);
        this.loginRequired = (Boolean) parcel.readValue(null);
        this.sticky = ((Boolean) parcel.readValue(null)).booleanValue();
        this.target = t;
    }

    public T getTarget() {
        return this.target;
    }

    public CustomAnimations getAnimations() {
        return this.animations;
    }

    public boolean isLoginRequired() {
        Boolean boolValueOf;
        Boolean bool = this.loginRequired;
        if (bool == null) {
            try {
                Class<?> internalTargetClass = getInternalTargetClass();
                if (internalTargetClass != null) {
                    boolValueOf = Boolean.valueOf(internalTargetClass.getAnnotation(AuthenticationRequired.class) != null);
                } else {
                    boolValueOf = Boolean.FALSE;
                }
                bool = boolValueOf;
            } catch (ClassNotFoundException e) {
                Boolean bool2 = Boolean.FALSE;
                DLog.w(e, "Checking for AuthenticationRequired annotation", new Object[0]);
                bool = bool2;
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

    public static class CustomAnimations implements Serializable {
        private static final long serialVersionUID = 1;
        public final int enter;
        public final int exit;
        public final int popEnter;
        public final int popExit;

        public CustomAnimations(int i, int i2, int i3, int i4) {
            this.enter = i;
            this.exit = i2;
            this.popEnter = i3;
            this.popExit = i4;
        }

        public CustomAnimations(int i, int i2) {
            this(i, i2, 0, 0);
        }
    }

    public static abstract class Builder<T extends Builder<T, P>, P> {
        private CustomAnimations animations;
        private Boolean loginRequired;
        protected Navigator navigator;
        protected P target;
        private String title = null;
        private boolean home = false;
        private boolean sticky = false;

        protected abstract NavigationEntry<P> build();

        protected abstract T self();

        protected Builder(Navigator navigator, P p) {
            this.target = (P) Preconditions.checkNotNull(p);
            this.navigator = navigator;
        }

        public void navigate() {
            Preconditions.checkNotNull(this.navigator, "The navigator instance is null when trying to execute a navigation entry. This could happen if the Builder was created manually outside the Navigator context.");
            this.navigator.navigateTo((NavigationEntry<?>) build());
        }

        public T withLoginCheck() {
            this.loginRequired = Boolean.TRUE;
            return (T) self();
        }

        public T withAnimations(CustomAnimations customAnimations) {
            this.animations = customAnimations;
            return (T) self();
        }
    }
}
