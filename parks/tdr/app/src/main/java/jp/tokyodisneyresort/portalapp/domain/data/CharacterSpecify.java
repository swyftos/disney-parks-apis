package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC1490c0;
import io.realm.E1;
import io.realm.W;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: CharacterSpecify.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0096\b\u0018\u00002\u00020\u0001B#\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\n\"\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/CharacterSpecify;", "Lio/realm/c0;", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/Actor;", "actors", "", "substituteMessage", "<init>", "(Lio/realm/W;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lio/realm/W;", "Zm", "()Lio/realm/W;", "setActors", "(Lio/realm/W;)V", "b", "Ljava/lang/String;", "an", "setSubstituteMessage", "(Ljava/lang/String;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class CharacterSpecify extends AbstractC1490c0 implements E1 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("actors")
    private W<Actor> actors;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("substituteMessage")
    private String substituteMessage;

    /* JADX WARN: Multi-variable type inference failed */
    public CharacterSpecify() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void Lb(W w) {
        this.actors = w;
    }

    /* JADX INFO: renamed from: P7, reason: from getter */
    public String getSubstituteMessage() {
        return this.substituteMessage;
    }

    public W<Actor> Zm() {
        return getActors();
    }

    public String an() {
        return getSubstituteMessage();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CharacterSpecify)) {
            return false;
        }
        CharacterSpecify characterSpecify = (CharacterSpecify) other;
        return t.a(Zm(), characterSpecify.Zm()) && t.a(an(), characterSpecify.an());
    }

    public int hashCode() {
        return (Zm().hashCode() * 31) + (an() == null ? 0 : an().hashCode());
    }

    /* JADX INFO: renamed from: jh, reason: from getter */
    public W getActors() {
        return this.actors;
    }

    public void pl(String str) {
        this.substituteMessage = str;
    }

    public String toString() {
        return "CharacterSpecify(actors=" + Zm() + ", substituteMessage=" + an() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ CharacterSpecify(W w, String str, int i, k kVar) {
        this((i & 1) != 0 ? new W() : w, (i & 2) != 0 ? null : str);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CharacterSpecify(W<Actor> w, String str) {
        t.f(w, "actors");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        Lb(w);
        pl(str);
    }
}
