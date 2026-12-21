package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC3465c0;
import io.realm.F1;
import io.realm.W;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: CharacterSpecify.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0096\b\u0018\u00002\u00020\u0001B#\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\n\"\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/CharacterSpecify;", "Lio/realm/c0;", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/Actor;", "actors", "", "substituteMessage", "<init>", "(Lio/realm/W;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lio/realm/W;", "Fn", "()Lio/realm/W;", "setActors", "(Lio/realm/W;)V", "b", "Ljava/lang/String;", "Gn", "setSubstituteMessage", "(Ljava/lang/String;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class CharacterSpecify extends AbstractC3465c0 implements F1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("actors")
    private W<Actor> actors;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("substituteMessage")
    private String substituteMessage;

    /* JADX WARN: Multi-variable type inference failed */
    public CharacterSpecify() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX INFO: renamed from: Eh, reason: from getter */
    public W getActors() {
        return this.actors;
    }

    public W<Actor> Fn() {
        return getActors();
    }

    public String Gn() {
        return getSubstituteMessage();
    }

    public void Rl(String str) {
        this.substituteMessage = str;
    }

    /* JADX INFO: renamed from: S7, reason: from getter */
    public String getSubstituteMessage() {
        return this.substituteMessage;
    }

    public void Wb(W w10) {
        this.actors = w10;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CharacterSpecify)) {
            return false;
        }
        CharacterSpecify characterSpecify = (CharacterSpecify) other;
        return C4448t.a(Fn(), characterSpecify.Fn()) && C4448t.a(Gn(), characterSpecify.Gn());
    }

    public int hashCode() {
        return (Fn().hashCode() * 31) + (Gn() == null ? 0 : Gn().hashCode());
    }

    public String toString() {
        return "CharacterSpecify(actors=" + Fn() + ", substituteMessage=" + Gn() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ CharacterSpecify(W w10, String str, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? new W() : w10, (i10 & 2) != 0 ? null : str);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CharacterSpecify(W<Actor> actors, String str) {
        C4448t.f(actors, "actors");
        if (this instanceof o) {
            ((o) this).jj();
        }
        Wb(actors);
        Rl(str);
    }
}
