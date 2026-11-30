package a0;

import a0.s;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0003"}, d2 = {"La0/u3;", "La0/s;", "V", "La0/v3;", "initialValue", "targetValue", "initialVelocity", "", "b", "(La0/s;La0/s;La0/s;)J", "", "getDurationMillis", "()I", "durationMillis", "f", "delayMillis", "animation-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface u3<V extends s> extends v3<V> {
    @Override // a0.r3
    default long b(@NotNull V initialValue, @NotNull V targetValue, @NotNull V initialVelocity) {
        return ((long) (f() + getDurationMillis())) * 1000000;
    }

    int f();

    int getDurationMillis();
}
