package com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/components/MediaStoryDestination;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "destination", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getDestination", "()Ljava/lang/String;", "MediaStoryHome", "MediaStoryNext", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum MediaStoryDestination {
    MediaStoryHome(MobileOrderMediaStoryNavigationKt.MEDIA_STORY_HOME),
    MediaStoryNext("mediaStory/{steps}/{currentStep}");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    private final String destination;

    MediaStoryDestination(String str) {
        this.destination = str;
    }

    @NotNull
    public static EnumEntries<MediaStoryDestination> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getDestination() {
        return this.destination;
    }
}
