package academy.hint

import academy.dictionary.WordEntry

interface HintService {
    fun textHint(entry: WordEntry): String
}

class DefaultHintService: HintService{
    override fun textHint(entry: WordEntry): String = entry.hint
}
