package com.disney.wdpro.support.video;

import com.disney.wdpro.commons.monitor.ReachabilityMonitor;
import com.disney.wdpro.commons.utils.GlueTextUtil;
import com.disney.wdpro.facility.repository.ExperienceRepository;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class VideoPlayerActivity_MembersInjector implements MembersInjector<VideoPlayerActivity> {
    public static void injectReachabilityMonitor(VideoPlayerActivity instance, ReachabilityMonitor reachabilityMonitor) {
        instance.reachabilityMonitor = reachabilityMonitor;
    }

    public static void injectVideoPlayerDelegate(VideoPlayerActivity instance, VideoPlayerDelegate videoPlayerDelegate) {
        instance.videoPlayerDelegate = videoPlayerDelegate;
    }

    public static void injectExperienceRepository(VideoPlayerActivity instance, ExperienceRepository experienceRepository) {
        instance.experienceRepository = experienceRepository;
    }

    public static void injectGlueTextUtil(VideoPlayerActivity instance, GlueTextUtil glueTextUtil) {
        instance.glueTextUtil = glueTextUtil;
    }
}
