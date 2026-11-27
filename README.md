# Практична робота 5. Скінчений автомат для слова TEST

Стани S0, S1, S2, S3 і F описані в enum State. SimpleAutomaton це перша версія, FixedAutomaton виправлена.
Перша версія не знаходить слово у рядках типу TTEST або TETEST, бо зайва T скидає її в S0.

Тести параметризовані: @MethodSource, @CsvSource, @ValueSource.
