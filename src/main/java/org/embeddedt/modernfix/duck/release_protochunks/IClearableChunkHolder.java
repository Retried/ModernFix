package org.embeddedt.modernfix.duck.release_protochunks;

import net.minecraft.world.level.chunk.ChunkStatus;

import java.util.concurrent.atomic.AtomicInteger;

public interface IClearableChunkHolder {
    /**
     * We don't want to drop FULL chunks, or chunks immediately surrouding FULL. So + 2 is the minimum we can drop.
     */
    int LOWEST_DROPPABLE_TICKET_LEVEL = 33 + 2;

    /**
     * Equivalent of 1.20 ChunkLevel.isLoaded.
     */
    static boolean isLoaded(int level) {
        return level <= 33 + ChunkStatus.maxDistance();
    }

    void mfix$resetProtoChunkFutures();

    AtomicInteger mfix$getGenerationRefCount();
}
