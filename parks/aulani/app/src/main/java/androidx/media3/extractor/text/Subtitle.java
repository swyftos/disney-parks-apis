package androidx.media3.extractor.text;

import androidx.media3.common.text.Cue;
import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public interface Subtitle {
    /* JADX INFO: renamed from: getCues */
    List<Cue> mo293getCues(long j);

    long getEventTime(int i);

    int getEventTimeCount();

    int getNextEventTimeIndex(long j);
}
