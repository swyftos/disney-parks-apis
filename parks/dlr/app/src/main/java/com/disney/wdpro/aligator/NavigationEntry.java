package com.disney.wdpro.aligator;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.common.base.s;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public abstract class NavigationEntry<T> implements Parcelable {
    private final b animations;
    private final boolean home;
    private final Boolean loginRequired;
    private final boolean sticky;
    private final T target;
    private final String title;

    protected NavigationEntry(a<?, T> aVar) {
        this.target = aVar.target;
        this.animations = ((a) aVar).animations;
        this.title = ((a) aVar).title;
        this.home = ((a) aVar).home;
        this.loginRequired = ((a) aVar).loginRequired;
        this.sticky = ((a) aVar).sticky;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public b getAnimations() {
        return this.animations;
    }

    public abstract Class<?> getInternalTargetClass() throws ClassNotFoundException;

    public T getTarget() {
        return this.target;
    }

    public String getTitle() {
        return this.title;
    }

    public boolean isHome() {
        return this.home;
    }

    public boolean isLoginRequired() {
        Boolean boolValueOf;
        Boolean bool = this.loginRequired;
        if (bool == null) {
            try {
                Class<?> internalTargetClass = getInternalTargetClass();
                if (internalTargetClass != null) {
                    boolValueOf = Boolean.valueOf(internalTargetClass.getAnnotation(com.disney.wdpro.aligator.b.class) != null);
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
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeValue(Boolean.valueOf(this.home));
        parcel.writeValue(this.title);
        parcel.writeValue(this.animations);
        parcel.writeValue(this.loginRequired);
        parcel.writeValue(Boolean.valueOf(this.sticky));
    }

    public static class b implements Serializable {
        private static final long serialVersionUID = 1;
        public final int enter;
        public final int exit;
        public final int popEnter;
        public final int popExit;

        public b(int i6, int i7, int i8, int i9) {
            this.enter = i6;
            this.exit = i7;
            this.popEnter = i8;
            this.popExit = i9;
        }

        public b(int i6, int i7) {
            this(i6, i7, 0, 0);
        }
    }

    public static abstract class a<T extends a<T, P>, P> {
        private b animations;
        private boolean home;
        private Boolean loginRequired;
        protected c navigator;
        private boolean sticky;
        protected P target;
        private String title;

        protected a(c cVar, P p6) {
            this.title = null;
            this.home = false;
            this.sticky = false;
            this.target = (P) s.s(p6);
            this.navigator = cVar;
        }

        protected abstract NavigationEntry<P> build();

        public void navigate() {
            s.t(this.navigator, "The navigator instance is null when trying to execute a navigation entry. This could happen if the Builder was created manually outside the Navigator context.");
            this.navigator.o(build());
        }

        protected abstract T self();

        public T sticky() {
            this.sticky = true;
            return (T) self();
        }

        public T withAnimations(b bVar) {
            this.animations = bVar;
            return (T) self();
        }

        public T withHome(boolean z5) {
            this.home = z5;
            return (T) self();
        }

        public T withLoginCheck() {
            this.loginRequired = Boolean.TRUE;
            return (T) self();
        }

        public T withTitle(String str) {
            this.title = str;
            return (T) self();
        }

        protected a(NavigationEntry<P> navigationEntry) {
            this.title = null;
            this.home = false;
            this.sticky = false;
            this.target = (P) ((NavigationEntry) navigationEntry).target;
            this.animations = ((NavigationEntry) navigationEntry).animations;
            this.title = ((NavigationEntry) navigationEntry).title;
            this.home = ((NavigationEntry) navigationEntry).home;
            this.loginRequired = ((NavigationEntry) navigationEntry).loginRequired;
            this.sticky = ((NavigationEntry) navigationEntry).sticky;
        }
    }

    protected NavigationEntry(Parcel parcel, T t5) {
        this.home = ((Boolean) parcel.readValue(null)).booleanValue();
        this.title = (String) parcel.readValue(null);
        this.animations = (b) parcel.readValue(null);
        this.loginRequired = (Boolean) parcel.readValue(null);
        this.sticky = ((Boolean) parcel.readValue(null)).booleanValue();
        this.target = t5;
    }
}
