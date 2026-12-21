package com.amplitude.android.internal;

import ch.qos.logback.core.CoreConstants;
import com.amplitude.core.events.Plan;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001:\u0001+BK\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\rJ\u0010\u0010\u0011\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0011\u0010\rJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\rJb\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0015\u0010\rJ\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u001dR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b \u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b!\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\"\u0010\rR\u0017\u0010\b\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b#\u0010\rR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b$\u0010\rR\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00010%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0013\u0010*\u001a\u0004\u0018\u00010\u00018F¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006,"}, d2 = {"Lcom/amplitude/android/internal/ViewTarget;", "", "_view", "", "className", "resourceName", "tag", "text", Plan.AMP_PLAN_SOURCE, "hierarchy", "<init>", "(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/amplitude/android/internal/ViewTarget;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Object;", "Ljava/lang/String;", "getClassName", "getResourceName", "getTag", "getText", "getSource", "getHierarchy", "Ljava/lang/ref/WeakReference;", "viewRef", "Ljava/lang/ref/WeakReference;", "getView", "()Ljava/lang/Object;", "view", "Type", "android_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class ViewTarget {
    private final Object _view;
    private final String className;
    private final String hierarchy;
    private final String resourceName;
    private final String source;
    private final String tag;
    private final String text;
    private final WeakReference viewRef;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003¨\u0006\u0004"}, d2 = {"Lcom/amplitude/android/internal/ViewTarget$Type;", "", "(Ljava/lang/String;I)V", "Clickable", "android_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum Type {
        Clickable
    }

    public static /* synthetic */ ViewTarget copy$default(ViewTarget viewTarget, Object obj, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj2) {
        if ((i & 1) != 0) {
            obj = viewTarget._view;
        }
        if ((i & 2) != 0) {
            str = viewTarget.className;
        }
        String str7 = str;
        if ((i & 4) != 0) {
            str2 = viewTarget.resourceName;
        }
        String str8 = str2;
        if ((i & 8) != 0) {
            str3 = viewTarget.tag;
        }
        String str9 = str3;
        if ((i & 16) != 0) {
            str4 = viewTarget.text;
        }
        String str10 = str4;
        if ((i & 32) != 0) {
            str5 = viewTarget.source;
        }
        String str11 = str5;
        if ((i & 64) != 0) {
            str6 = viewTarget.hierarchy;
        }
        return viewTarget.copy(obj, str7, str8, str9, str10, str11, str6);
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getClassName() {
        return this.className;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getResourceName() {
        return this.resourceName;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTag() {
        return this.tag;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getHierarchy() {
        return this.hierarchy;
    }

    @NotNull
    public final ViewTarget copy(@Nullable Object _view, @Nullable String className, @Nullable String resourceName, @Nullable String tag, @Nullable String text, @NotNull String source, @Nullable String hierarchy) {
        Intrinsics.checkNotNullParameter(source, Plan.AMP_PLAN_SOURCE);
        return new ViewTarget(_view, className, resourceName, tag, text, source, hierarchy);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ViewTarget)) {
            return false;
        }
        ViewTarget viewTarget = (ViewTarget) other;
        return Intrinsics.areEqual(this._view, viewTarget._view) && Intrinsics.areEqual(this.className, viewTarget.className) && Intrinsics.areEqual(this.resourceName, viewTarget.resourceName) && Intrinsics.areEqual(this.tag, viewTarget.tag) && Intrinsics.areEqual(this.text, viewTarget.text) && Intrinsics.areEqual(this.source, viewTarget.source) && Intrinsics.areEqual(this.hierarchy, viewTarget.hierarchy);
    }

    public int hashCode() {
        Object obj = this._view;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        String str = this.className;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.resourceName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.tag;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.text;
        int iHashCode5 = (((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.source.hashCode()) * 31;
        String str5 = this.hierarchy;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ViewTarget(_view=" + this._view + ", className=" + this.className + ", resourceName=" + this.resourceName + ", tag=" + this.tag + ", text=" + this.text + ", source=" + this.source + ", hierarchy=" + this.hierarchy + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    public ViewTarget(@Nullable Object obj, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @NotNull String str5, @Nullable String str6) {
        Intrinsics.checkNotNullParameter(str5, Plan.AMP_PLAN_SOURCE);
        this._view = obj;
        this.className = str;
        this.resourceName = str2;
        this.tag = str3;
        this.text = str4;
        this.source = str5;
        this.hierarchy = str6;
        this.viewRef = new WeakReference(obj);
    }

    @Nullable
    public final String getClassName() {
        return this.className;
    }

    @Nullable
    public final String getResourceName() {
        return this.resourceName;
    }

    @Nullable
    public final String getTag() {
        return this.tag;
    }

    @Nullable
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final String getSource() {
        return this.source;
    }

    @Nullable
    public final String getHierarchy() {
        return this.hierarchy;
    }

    @Nullable
    public final Object getView() {
        return this.viewRef.get();
    }
}
