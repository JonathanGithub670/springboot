/**
 * ============================================================
 * Aplikasi Data Pribadi — Frontend Application Script
 * ============================================================
 */

$(document).ready(function () {

    // ========================================================
    // 1. DELETE CONFIRMATION MODAL
    // ========================================================
    $(document).on('click', '.btn-delete', function () {
        var nik = $(this).data('nik');
        var nama = $(this).data('nama');

        // Populate the modal with the person's name
        $('#deleteNama').text(nama);

        // Set the delete URL dynamically
        var deleteUrl = '/data-pribadi/delete/' + nik;
        $('#confirmDeleteBtn').attr('href', deleteUrl);

        // Show the modal
        var deleteModal = new bootstrap.Modal(document.getElementById('deleteModal'));
        deleteModal.show();
    });

    // ========================================================
    // 2. AUTO-CLOSE ALERTS AFTER 3 SECONDS
    // ========================================================
    setTimeout(function () {
        $('.premium-alert').each(function () {
            var alertEl = $(this);
            alertEl.animate({ opacity: 0, marginTop: '-10px' }, 400, function () {
                var bsAlert = bootstrap.Alert.getOrCreateInstance(alertEl[0]);
                if (bsAlert) {
                    bsAlert.close();
                }
            });
        });
    }, 3000);

    // ========================================================
    // 3. SMOOTH SCROLL BEHAVIOR
    // ========================================================
    $('a[href^="#"]').on('click', function (e) {
        var target = $(this.getAttribute('href'));
        if (target.length) {
            e.preventDefault();
            $('html, body').animate({
                scrollTop: target.offset().top - 80
            }, 600, 'swing');
        }
    });

    // ========================================================
    // 4. TABLE ROW HOVER ANIMATION
    // ========================================================
    $(document).on('mouseenter', '.data-row', function () {
        $(this).css({
            'transition': 'all 0.2s ease',
            'box-shadow': '0 2px 12px rgba(14, 165, 233, 0.08)'
        });
    });

    $(document).on('mouseleave', '.data-row', function () {
        $(this).css({
            'box-shadow': 'none'
        });
    });

    // Add sequential animation delay to each data row
    $('.data-row').each(function (index) {
        $(this).css('--row-index', index);
    });

    // ========================================================
    // 5. SEARCH FORM — SHOW ALL DATA IF BOTH FIELDS EMPTY
    // ========================================================
    $('#searchForm').on('submit', function (e) {
        var nikVal = $.trim($('#searchNik').val());
        var namaVal = $.trim($('#searchNama').val());

        // If both fields are empty, redirect to the main listing (show all data)
        if (nikVal === '' && namaVal === '') {
            e.preventDefault();
            window.location.href = '/data-pribadi';
        }
    });

    // ========================================================
    // 6. SIDEBAR TOGGLE (Mobile)
    // ========================================================
    $('#sidebarToggle').on('click', function () {
        $('#sidebar').toggleClass('active');
        $('#sidebarOverlay').toggleClass('active');
    });

    $('#sidebarOverlay').on('click', function () {
        $('#sidebar').removeClass('active');
        $(this).removeClass('active');
    });

    // ========================================================
    // 7. FORM INPUT ENHANCEMENTS
    // ========================================================
    // Add focus class to parent card when form input is focused
    $('.form-control, .form-select').on('focus', function () {
        $(this).closest('.col-md-6, .col-12').addClass('field-focused');
    });

    $('.form-control, .form-select').on('blur', function () {
        $(this).closest('.col-md-6, .col-12').removeClass('field-focused');
    });

    // ========================================================
    // 8. TOOLTIP INITIALIZATION
    // ========================================================
    var tooltipTriggerList = [].slice.call(document.querySelectorAll('[data-bs-toggle="tooltip"]'));
    tooltipTriggerList.forEach(function (tooltipTriggerEl) {
        new bootstrap.Tooltip(tooltipTriggerEl);
    });

    // ========================================================
    // 9. BACK TO TOP — SMOOTH SCROLL ON PAGE LOAD
    // ========================================================
    if (window.location.hash) {
        var hashTarget = $(window.location.hash);
        if (hashTarget.length) {
            $('html, body').animate({
                scrollTop: hashTarget.offset().top - 80
            }, 600);
        }
    }

});
