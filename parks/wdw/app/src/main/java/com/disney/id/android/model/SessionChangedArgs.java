package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0018\u00010\u0001j\u0004\u0018\u0001`\u0005\u0012\u000e\u0010\u0006\u001a\n\u0018\u00010\u0001j\u0004\u0018\u0001`\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000f\u001a\n\u0018\u00010\u0001j\u0004\u0018\u0001`\u0005HÆ\u0003J\u0011\u0010\u0010\u001a\n\u0018\u00010\u0001j\u0004\u0018\u0001`\u0005HÆ\u0003J9\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0018\u00010\u0001j\u0004\u0018\u0001`\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0018\u00010\u0001j\u0004\u0018\u0001`\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0018\u00010\u0001j\u0004\u0018\u0001`\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0006\u001a\n\u0018\u00010\u0001j\u0004\u0018\u0001`\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/id/android/model/SessionChangedArgs;", C4Constants.LogDomain.DEFAULT, "accessToken", C4Constants.LogDomain.DEFAULT, "old", "Lcom/disney/id/android/Session;", "new", "<init>", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V", "getAccessToken", "()Ljava/lang/String;", "getOld", "()Ljava/lang/Object;", "getNew", "component1", "component2", "component3", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentityStreamingInterface"}, k = 1, mv = {2, 0, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class SessionChangedArgs {

    @Nullable
    private final String accessToken;

    @Nullable
    private final Object new;

    @Nullable
    private final Object old;

    public SessionChangedArgs(@Nullable String str, @Nullable Object obj, @Nullable Object obj2) {
        this.accessToken = str;
        this.old = obj;
        this.new = obj2;
    }

    public static /* synthetic */ SessionChangedArgs copy$default(SessionChangedArgs sessionChangedArgs, String str, Object obj, Object obj2, int i, Object obj3) {
        if ((i & 1) != 0) {
            str = sessionChangedArgs.accessToken;
        }
        if ((i & 2) != 0) {
            obj = sessionChangedArgs.old;
        }
        if ((i & 4) != 0) {
            obj2 = sessionChangedArgs.new;
        }
        return sessionChangedArgs.copy(str, obj, obj2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccessToken() {
        return this.accessToken;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Object getOld() {
        return this.old;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Object getNew() {
        return this.new;
    }

    @NotNull
    public final SessionChangedArgs copy(@Nullable String accessToken, @Nullable Object old, @Nullable Object obj) {
        return new SessionChangedArgs(accessToken, old, obj);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SessionChangedArgs)) {
            return false;
        }
        SessionChangedArgs sessionChangedArgs = (SessionChangedArgs) other;
        return Intrinsics.areEqual(this.accessToken, sessionChangedArgs.accessToken) && Intrinsics.areEqual(this.old, sessionChangedArgs.old) && Intrinsics.areEqual(this.new, sessionChangedArgs.new);
    }

    @Nullable
    public final String getAccessToken() {
        return this.accessToken;
    }

    @Nullable
    public final Object getNew() {
        return this.new;
    }

    @Nullable
    public final Object getOld() {
        return this.old;
    }

    public int hashCode() {
        String str = this.accessToken;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Object obj = this.old;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.new;
        return iHashCode2 + (obj2 != null ? obj2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SessionChangedArgs(accessToken=" + this.accessToken + ", old=" + this.old + ", new=" + this.new + ")";
    }
}
