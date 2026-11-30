package androidx.media3.extractor;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public interface TrackAwareSeekMap extends SeekMap {
    SeekMap.SeekPoints getSeekPoints(long j, int i);

    boolean isSeekable(int i);
}
