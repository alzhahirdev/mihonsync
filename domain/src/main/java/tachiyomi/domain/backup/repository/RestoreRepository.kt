package tachiyomi.domain.backup.repository

import tachiyomi.domain.backup.model.RestoredManga
import tachiyomi.domain.manga.model.Manga
import tachiyomi.domain.manga.model.MangaUpdate

interface RestoreRepository {

    /**
     * Restores [entries] all together: either every one of them is restored or none is. [update] is what to change on each
     * entry once its chapters and history are in place, and is part of the same all-or-nothing restore.
     *
     * When [isSync] is set, the incoming state is written as sync-driven: the backup's change counters are
     * kept and the entries are not counted as local changes.
     */
    suspend fun restoreManga(
        entries: List<RestoredManga>,
        isSync: Boolean = false,
        update: suspend (Manga) -> MangaUpdate,
    )
}
